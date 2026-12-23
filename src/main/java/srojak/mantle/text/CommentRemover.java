/**
 * Copyright © 2026 Stephen Rojak.
 * 
 * This file is part of the srojak Java portfolio.
 * 
 * The srojak Java portfolio is free software: you can redistribute it and/or modify it
 * under the terms of the GNU General Public License as published by the Free Software Foundation,
 * version 3 of the License.
 * 
 * The srojak Java portfolio is distributed in the hope that it will be useful, 
 * but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 * or FITNESS FOR A PARTICULAR PURPOSE. See the GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License along with this portfolio.
 * If not, see <https://www.gnu.org/licenses/>.
 */
package srojak.mantle.text;

import java.util.Objects;

/**
 * @author Stephen Rojak
 *
 */
public class CommentRemover {
	private CharSequence _seqLineComment;
	
	private static final CharSequence MULTILINE_COMMENT_START;
	private static final CharSequence MULTILINE_COMMENT_END;
	
	static {
		MULTILINE_COMMENT_START = new String("/*");
		MULTILINE_COMMENT_END = new String("*/");
	}
	
	public CommentRemover(CharSequence cseqLineComment) {
		Objects.requireNonNull(cseqLineComment, "cseqLineComment");
		_seqLineComment = cseqLineComment;
	}
	
	private boolean matchAtIndex(String strInput, int indexStart, CharSequence seq) {
		int szCompar = seq.length();
		if ((indexStart + szCompar) > strInput.length()) {
			// it can't match
			return false;
		}
		for (int idx = 0; idx < seq.length(); idx++) {
			if (strInput.charAt(indexStart + idx) != seq.charAt(idx)) {
				return false;
			}
		}
		return true;
	}
	
	public String removeCommentsFrom(String strInput) {
		Objects.requireNonNull(strInput, "strInput");
		StringBuilder sbOutput = new StringBuilder();
		boolean bIsInLineComment = false;
		boolean bIsInMultiLineComment = false;
		for (int idx = 0; idx < strInput.length(); ) {
			char c = strInput.charAt(idx);
			if (bIsInMultiLineComment) {
				if (c == MULTILINE_COMMENT_END.charAt(0)) {
					if (matchAtIndex(strInput, idx, MULTILINE_COMMENT_END)) {
						// drop one whitespace character
						sbOutput.append(' ');
						bIsInMultiLineComment = false;
						idx += MULTILINE_COMMENT_END.length();
						continue;
					}
				} else if (c == '\n') {
					// carry it forward so line counts match up
					sbOutput.append(c);
				}
				idx++;
				continue;
			}
			if (bIsInLineComment) {
				if (c == '\n') {
					bIsInLineComment = false;
					sbOutput.append(c);
				}
				idx++;
				continue;
			}
			if (c == MULTILINE_COMMENT_START.charAt(0)) {
				if (matchAtIndex(strInput, idx, MULTILINE_COMMENT_START)) {
					bIsInMultiLineComment = true;
					idx += MULTILINE_COMMENT_START.length();
					continue;
				}
			}
			if (c == _seqLineComment.charAt(0)) {
				if (matchAtIndex(strInput, idx, _seqLineComment)) {
					bIsInLineComment = true;
					idx += _seqLineComment.length();
					continue;
				}
			}
			sbOutput.append(c);
			idx++;
		}
		return sbOutput.toString();
	}
}
