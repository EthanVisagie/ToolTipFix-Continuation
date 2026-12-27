package net.kyrptonaught.tooltipfix;

import java.util.ArrayList;
import java.util.List;
import net.kyrptonaught.tooltipfix.mixin.ClientTextTooltipAccessor;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTextTooltip;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.FormattedCharSink;
import net.minecraft.util.StringDecomposer;

public final class TooltipLayout {
    private static final int CURSOR_OFFSET = 12;
    private static final int BORDER = 4;

    private TooltipLayout() {}

    public static List<ClientTooltipComponent> wrap(List<ClientTooltipComponent> lines, Font font, int x, int screenWidth) {
        // Let vanilla flip the tooltip when the wider side is on the left.
        int width = Math.max(1, Math.max(x, screenWidth - x) - CURSOR_OFFSET - BORDER);
        List<ClientTooltipComponent> result = null;
        for (int i = 0; i < lines.size(); i++) {
            ClientTooltipComponent line = lines.get(i);
            if (line instanceof ClientTextTooltip text) {
                FormattedCharSequence chars = ((ClientTextTooltipAccessor) text).tooltipfix$text();
                if (text.getWidth(font) > width || !chars.accept(new BreakDetector())) {
                    if (result == null) {
                        result = new ArrayList<>(lines.subList(0, i));
                    }
                    new LineWriter(font, width, result).write(chars);
                    continue;
                }
            }
            if (result != null) {
                result.add(line);
            }
        }
        return result == null ? lines : result;
    }

    private static final class BreakDetector implements FormattedCharSink {
        private boolean backslash;

        @Override
        public boolean accept(int index, Style style, int codePoint) {
            boolean lineBreak = codePoint == '\n' || (backslash && codePoint == 'n');
            backslash = codePoint == '\\';
            return !lineBreak;
        }
    }

    // Build styled runs, not one component per glyph. A literal \n can span two styles.
    private static final class LineWriter implements FormattedCharSink {
        private final Font font;
        private final int width;
        private final List<ClientTooltipComponent> output;
        private final List<FormattedText> runs = new ArrayList<>();
        private final StringBuilder run = new StringBuilder();
        private Style style = Style.EMPTY;

        LineWriter(Font font, int width, List<ClientTooltipComponent> output) {
            this.font = font;
            this.width = width;
            this.output = output;
        }

        void write(FormattedCharSequence chars) {
            chars.accept(this);
            finishLine();
        }

        @Override
        public boolean accept(int index, Style next, int codePoint) {
            if (codePoint == 'n' && !run.isEmpty() && run.charAt(run.length() - 1) == '\\') {
                run.setLength(run.length() - 1);
                finishLine();
            } else if (codePoint == '\n') {
                finishLine();
            } else {
                if (!style.equals(next)) {
                    finishRun();
                    style = next;
                }
                run.appendCodePoint(codePoint);
            }
            return true;
        }

        private void finishRun() {
            if (!run.isEmpty()) {
                runs.add(FormattedText.of(run.toString(), style));
                run.setLength(0);
            }
        }

        private void finishLine() {
            finishRun();
            if (runs.isEmpty()) {
                output.add(ClientTooltipComponent.create(FormattedCharSequence.EMPTY));
                return;
            }
            FormattedText paragraph = FormattedText.composite(List.copyOf(runs));
            for (FormattedText line : font.getSplitter().splitLines(paragraph, width, Style.EMPTY)) {
                // Tooltip glyphs are already in visual order. Avoid applying bidi a second time.
                output.add(ClientTooltipComponent.create(
                        sink -> StringDecomposer.iterateFormatted(line, Style.EMPTY, sink)));
            }
            runs.clear();
        }
    }
}
