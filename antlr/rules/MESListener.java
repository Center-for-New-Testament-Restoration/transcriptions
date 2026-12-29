// Generated from MES.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link MESParser}.
 */
public interface MESListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link MESParser#start}.
	 * @param ctx the parse tree
	 */
	void enterStart(MESParser.StartContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#start}.
	 * @param ctx the parse tree
	 */
	void exitStart(MESParser.StartContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#lines}.
	 * @param ctx the parse tree
	 */
	void enterLines(MESParser.LinesContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#lines}.
	 * @param ctx the parse tree
	 */
	void exitLines(MESParser.LinesContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#line}.
	 * @param ctx the parse tree
	 */
	void enterLine(MESParser.LineContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#line}.
	 * @param ctx the parse tree
	 */
	void exitLine(MESParser.LineContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#reference}.
	 * @param ctx the parse tree
	 */
	void enterReference(MESParser.ReferenceContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#reference}.
	 * @param ctx the parse tree
	 */
	void exitReference(MESParser.ReferenceContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#book}.
	 * @param ctx the parse tree
	 */
	void enterBook(MESParser.BookContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#book}.
	 * @param ctx the parse tree
	 */
	void exitBook(MESParser.BookContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#chapter}.
	 * @param ctx the parse tree
	 */
	void enterChapter(MESParser.ChapterContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#chapter}.
	 * @param ctx the parse tree
	 */
	void exitChapter(MESParser.ChapterContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#verse}.
	 * @param ctx the parse tree
	 */
	void enterVerse(MESParser.VerseContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#verse}.
	 * @param ctx the parse tree
	 */
	void exitVerse(MESParser.VerseContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#text}.
	 * @param ctx the parse tree
	 */
	void enterText(MESParser.TextContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#text}.
	 * @param ctx the parse tree
	 */
	void exitText(MESParser.TextContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#segment}.
	 * @param ctx the parse tree
	 */
	void enterSegment(MESParser.SegmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#segment}.
	 * @param ctx the parse tree
	 */
	void exitSegment(MESParser.SegmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#empty}.
	 * @param ctx the parse tree
	 */
	void enterEmpty(MESParser.EmptyContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#empty}.
	 * @param ctx the parse tree
	 */
	void exitEmpty(MESParser.EmptyContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#words}.
	 * @param ctx the parse tree
	 */
	void enterWords(MESParser.WordsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#words}.
	 * @param ctx the parse tree
	 */
	void exitWords(MESParser.WordsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#word}.
	 * @param ctx the parse tree
	 */
	void enterWord(MESParser.WordContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#word}.
	 * @param ctx the parse tree
	 */
	void exitWord(MESParser.WordContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#glyph}.
	 * @param ctx the parse tree
	 */
	void enterGlyph(MESParser.GlyphContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#glyph}.
	 * @param ctx the parse tree
	 */
	void exitGlyph(MESParser.GlyphContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterCondition(MESParser.ConditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitCondition(MESParser.ConditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#prefix}.
	 * @param ctx the parse tree
	 */
	void enterPrefix(MESParser.PrefixContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#prefix}.
	 * @param ctx the parse tree
	 */
	void exitPrefix(MESParser.PrefixContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#suffix}.
	 * @param ctx the parse tree
	 */
	void enterSuffix(MESParser.SuffixContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#suffix}.
	 * @param ctx the parse tree
	 */
	void exitSuffix(MESParser.SuffixContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#altReference}.
	 * @param ctx the parse tree
	 */
	void enterAltReference(MESParser.AltReferenceContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#altReference}.
	 * @param ctx the parse tree
	 */
	void exitAltReference(MESParser.AltReferenceContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#break}.
	 * @param ctx the parse tree
	 */
	void enterBreak(MESParser.BreakContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#break}.
	 * @param ctx the parse tree
	 */
	void exitBreak(MESParser.BreakContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#wordAttribute}.
	 * @param ctx the parse tree
	 */
	void enterWordAttribute(MESParser.WordAttributeContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#wordAttribute}.
	 * @param ctx the parse tree
	 */
	void exitWordAttribute(MESParser.WordAttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#abbreviation}.
	 * @param ctx the parse tree
	 */
	void enterAbbreviation(MESParser.AbbreviationContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#abbreviation}.
	 * @param ctx the parse tree
	 */
	void exitAbbreviation(MESParser.AbbreviationContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#vid}.
	 * @param ctx the parse tree
	 */
	void enterVid(MESParser.VidContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#vid}.
	 * @param ctx the parse tree
	 */
	void exitVid(MESParser.VidContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#correction}.
	 * @param ctx the parse tree
	 */
	void enterCorrection(MESParser.CorrectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#correction}.
	 * @param ctx the parse tree
	 */
	void exitCorrection(MESParser.CorrectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MESParser#edit}.
	 * @param ctx the parse tree
	 */
	void enterEdit(MESParser.EditContext ctx);
	/**
	 * Exit a parse tree produced by {@link MESParser#edit}.
	 * @param ctx the parse tree
	 */
	void exitEdit(MESParser.EditContext ctx);
}