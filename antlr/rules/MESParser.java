// Generated from MES.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class MESParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		NEWLINE=1, SPACE=2, TAB=3, DIGIT=4, VERSE_MARKER=5, BREAK_PAGE=6, BREAK_COLUMN=7, 
		BREAK_LINE=8, REMNANT_LINE=9, REMNANT_VERSE=10, POSITIVE=11, NEGATIVE=12, 
		SUPPLIED=13, NOMINA_SACRA=14, NUMERIC_VALUE=15, DAMAGED=16, MISSING=17, 
		LETTER=18, CORRECTOR=19, OPEN=20, CLOSED=21;
	public static final int
		RULE_start = 0, RULE_lines = 1, RULE_line = 2, RULE_reference = 3, RULE_book = 4, 
		RULE_chapter = 5, RULE_verse = 6, RULE_text = 7, RULE_segment = 8, RULE_empty = 9, 
		RULE_words = 10, RULE_word = 11, RULE_glyph = 12, RULE_condition = 13, 
		RULE_prefix = 14, RULE_suffix = 15, RULE_altReference = 16, RULE_break = 17, 
		RULE_wordAttribute = 18, RULE_abbreviation = 19, RULE_vid = 20, RULE_correction = 21, 
		RULE_edit = 22;
	private static String[] makeRuleNames() {
		return new String[] {
			"start", "lines", "line", "reference", "book", "chapter", "verse", "text", 
			"segment", "empty", "words", "word", "glyph", "condition", "prefix", 
			"suffix", "altReference", "break", "wordAttribute", "abbreviation", "vid", 
			"correction", "edit"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, "' '", "'\\t'", null, "'\\u22C4'", "'\\'", "'|'", "'/'", 
			"'&'", "'*'", "'+'", "'-'", "'~'", "'='", "'$'", "'%'", "'^'", null, 
			null, "'{'", "'}'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "NEWLINE", "SPACE", "TAB", "DIGIT", "VERSE_MARKER", "BREAK_PAGE", 
			"BREAK_COLUMN", "BREAK_LINE", "REMNANT_LINE", "REMNANT_VERSE", "POSITIVE", 
			"NEGATIVE", "SUPPLIED", "NOMINA_SACRA", "NUMERIC_VALUE", "DAMAGED", "MISSING", 
			"LETTER", "CORRECTOR", "OPEN", "CLOSED"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "MES.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public MESParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StartContext extends ParserRuleContext {
		public LinesContext lines() {
			return getRuleContext(LinesContext.class,0);
		}
		public TerminalNode EOF() { return getToken(MESParser.EOF, 0); }
		public StartContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_start; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterStart(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitStart(this);
		}
	}

	public final StartContext start() throws RecognitionException {
		StartContext _localctx = new StartContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_start);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(46);
			lines();
			setState(47);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LinesContext extends ParserRuleContext {
		public List<LineContext> line() {
			return getRuleContexts(LineContext.class);
		}
		public LineContext line(int i) {
			return getRuleContext(LineContext.class,i);
		}
		public LinesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lines; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterLines(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitLines(this);
		}
	}

	public final LinesContext lines() throws RecognitionException {
		LinesContext _localctx = new LinesContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_lines);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(52);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==DIGIT) {
				{
				{
				setState(49);
				line();
				}
				}
				setState(54);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LineContext extends ParserRuleContext {
		public ReferenceContext reference() {
			return getRuleContext(ReferenceContext.class,0);
		}
		public TerminalNode TAB() { return getToken(MESParser.TAB, 0); }
		public TerminalNode NEWLINE() { return getToken(MESParser.NEWLINE, 0); }
		public TextContext text() {
			return getRuleContext(TextContext.class,0);
		}
		public EmptyContext empty() {
			return getRuleContext(EmptyContext.class,0);
		}
		public LineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_line; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitLine(this);
		}
	}

	public final LineContext line() throws RecognitionException {
		LineContext _localctx = new LineContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_line);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(55);
			reference();
			setState(56);
			match(TAB);
			setState(59);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,1,_ctx) ) {
			case 1:
				{
				setState(57);
				text();
				}
				break;
			case 2:
				{
				setState(58);
				empty();
				}
				break;
			}
			setState(61);
			match(NEWLINE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReferenceContext extends ParserRuleContext {
		public BookContext book() {
			return getRuleContext(BookContext.class,0);
		}
		public ChapterContext chapter() {
			return getRuleContext(ChapterContext.class,0);
		}
		public VerseContext verse() {
			return getRuleContext(VerseContext.class,0);
		}
		public ReferenceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_reference; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterReference(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitReference(this);
		}
	}

	public final ReferenceContext reference() throws RecognitionException {
		ReferenceContext _localctx = new ReferenceContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_reference);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(63);
			book();
			setState(64);
			chapter();
			setState(65);
			verse();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BookContext extends ParserRuleContext {
		public List<TerminalNode> DIGIT() { return getTokens(MESParser.DIGIT); }
		public TerminalNode DIGIT(int i) {
			return getToken(MESParser.DIGIT, i);
		}
		public BookContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_book; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterBook(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitBook(this);
		}
	}

	public final BookContext book() throws RecognitionException {
		BookContext _localctx = new BookContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_book);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(67);
			match(DIGIT);
			setState(68);
			match(DIGIT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ChapterContext extends ParserRuleContext {
		public List<TerminalNode> DIGIT() { return getTokens(MESParser.DIGIT); }
		public TerminalNode DIGIT(int i) {
			return getToken(MESParser.DIGIT, i);
		}
		public ChapterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_chapter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterChapter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitChapter(this);
		}
	}

	public final ChapterContext chapter() throws RecognitionException {
		ChapterContext _localctx = new ChapterContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_chapter);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(70);
			match(DIGIT);
			setState(71);
			match(DIGIT);
			setState(72);
			match(DIGIT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VerseContext extends ParserRuleContext {
		public List<TerminalNode> DIGIT() { return getTokens(MESParser.DIGIT); }
		public TerminalNode DIGIT(int i) {
			return getToken(MESParser.DIGIT, i);
		}
		public VerseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_verse; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterVerse(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitVerse(this);
		}
	}

	public final VerseContext verse() throws RecognitionException {
		VerseContext _localctx = new VerseContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_verse);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(74);
			match(DIGIT);
			setState(75);
			match(DIGIT);
			setState(76);
			match(DIGIT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TextContext extends ParserRuleContext {
		public List<SegmentContext> segment() {
			return getRuleContexts(SegmentContext.class);
		}
		public SegmentContext segment(int i) {
			return getRuleContext(SegmentContext.class,i);
		}
		public List<TerminalNode> SPACE() { return getTokens(MESParser.SPACE); }
		public TerminalNode SPACE(int i) {
			return getToken(MESParser.SPACE, i);
		}
		public TextContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_text; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterText(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitText(this);
		}
	}

	public final TextContext text() throws RecognitionException {
		TextContext _localctx = new TextContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_text);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(78);
			segment();
			setState(83);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==SPACE) {
				{
				{
				setState(79);
				match(SPACE);
				setState(80);
				segment();
				}
				}
				setState(85);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SegmentContext extends ParserRuleContext {
		public WordContext word() {
			return getRuleContext(WordContext.class,0);
		}
		public CorrectionContext correction() {
			return getRuleContext(CorrectionContext.class,0);
		}
		public SegmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_segment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterSegment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitSegment(this);
		}
	}

	public final SegmentContext segment() throws RecognitionException {
		SegmentContext _localctx = new SegmentContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_segment);
		try {
			setState(88);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VERSE_MARKER:
			case BREAK_PAGE:
			case BREAK_COLUMN:
			case BREAK_LINE:
			case REMNANT_LINE:
			case REMNANT_VERSE:
			case POSITIVE:
			case NEGATIVE:
			case SUPPLIED:
			case NOMINA_SACRA:
			case NUMERIC_VALUE:
			case LETTER:
				enterOuterAlt(_localctx, 1);
				{
				setState(86);
				word();
				}
				break;
			case DIGIT:
				enterOuterAlt(_localctx, 2);
				{
				setState(87);
				correction();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EmptyContext extends ParserRuleContext {
		public VidContext vid() {
			return getRuleContext(VidContext.class,0);
		}
		public TerminalNode SUPPLIED() { return getToken(MESParser.SUPPLIED, 0); }
		public EmptyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_empty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterEmpty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitEmpty(this);
		}
	}

	public final EmptyContext empty() throws RecognitionException {
		EmptyContext _localctx = new EmptyContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_empty);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(90);
			vid();
			setState(92);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SUPPLIED) {
				{
				setState(91);
				match(SUPPLIED);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WordsContext extends ParserRuleContext {
		public List<WordContext> word() {
			return getRuleContexts(WordContext.class);
		}
		public WordContext word(int i) {
			return getRuleContext(WordContext.class,i);
		}
		public List<TerminalNode> SPACE() { return getTokens(MESParser.SPACE); }
		public TerminalNode SPACE(int i) {
			return getToken(MESParser.SPACE, i);
		}
		public WordsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_words; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterWords(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitWords(this);
		}
	}

	public final WordsContext words() throws RecognitionException {
		WordsContext _localctx = new WordsContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_words);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(94);
			word();
			setState(99);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==SPACE) {
				{
				{
				setState(95);
				match(SPACE);
				setState(96);
				word();
				}
				}
				setState(101);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WordContext extends ParserRuleContext {
		public PrefixContext prefix() {
			return getRuleContext(PrefixContext.class,0);
		}
		public WordAttributeContext wordAttribute() {
			return getRuleContext(WordAttributeContext.class,0);
		}
		public SuffixContext suffix() {
			return getRuleContext(SuffixContext.class,0);
		}
		public List<GlyphContext> glyph() {
			return getRuleContexts(GlyphContext.class);
		}
		public GlyphContext glyph(int i) {
			return getRuleContext(GlyphContext.class,i);
		}
		public WordContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_word; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterWord(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitWord(this);
		}
	}

	public final WordContext word() throws RecognitionException {
		WordContext _localctx = new WordContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_word);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(102);
			prefix();
			setState(103);
			wordAttribute();
			setState(105); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(104);
					glyph();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(107); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			setState(109);
			suffix();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class GlyphContext extends ParserRuleContext {
		public TerminalNode LETTER() { return getToken(MESParser.LETTER, 0); }
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public BreakContext break_() {
			return getRuleContext(BreakContext.class,0);
		}
		public GlyphContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_glyph; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterGlyph(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitGlyph(this);
		}
	}

	public final GlyphContext glyph() throws RecognitionException {
		GlyphContext _localctx = new GlyphContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_glyph);
		int _la;
		try {
			setState(116);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LETTER:
				enterOuterAlt(_localctx, 1);
				{
				{
				setState(111);
				match(LETTER);
				setState(113);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DAMAGED || _la==MISSING) {
					{
					setState(112);
					condition();
					}
				}

				}
				}
				break;
			case BREAK_PAGE:
			case BREAK_COLUMN:
			case BREAK_LINE:
				enterOuterAlt(_localctx, 2);
				{
				setState(115);
				break_();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConditionContext extends ParserRuleContext {
		public TerminalNode DAMAGED() { return getToken(MESParser.DAMAGED, 0); }
		public TerminalNode MISSING() { return getToken(MESParser.MISSING, 0); }
		public ConditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterCondition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitCondition(this);
		}
	}

	public final ConditionContext condition() throws RecognitionException {
		ConditionContext _localctx = new ConditionContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_condition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(118);
			_la = _input.LA(1);
			if ( !(_la==DAMAGED || _la==MISSING) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrefixContext extends ParserRuleContext {
		public AltReferenceContext altReference() {
			return getRuleContext(AltReferenceContext.class,0);
		}
		public List<BreakContext> break_() {
			return getRuleContexts(BreakContext.class);
		}
		public BreakContext break_(int i) {
			return getRuleContext(BreakContext.class,i);
		}
		public TerminalNode REMNANT_LINE() { return getToken(MESParser.REMNANT_LINE, 0); }
		public TerminalNode REMNANT_VERSE() { return getToken(MESParser.REMNANT_VERSE, 0); }
		public PrefixContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_prefix; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterPrefix(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitPrefix(this);
		}
	}

	public final PrefixContext prefix() throws RecognitionException {
		PrefixContext _localctx = new PrefixContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_prefix);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(121);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==VERSE_MARKER) {
				{
				setState(120);
				altReference();
				}
			}

			setState(126);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(123);
					break_();
					}
					} 
				}
				setState(128);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
			}
			setState(130);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==REMNANT_LINE) {
				{
				setState(129);
				match(REMNANT_LINE);
				}
			}

			setState(133);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==REMNANT_VERSE) {
				{
				setState(132);
				match(REMNANT_VERSE);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SuffixContext extends ParserRuleContext {
		public TerminalNode REMNANT_VERSE() { return getToken(MESParser.REMNANT_VERSE, 0); }
		public TerminalNode REMNANT_LINE() { return getToken(MESParser.REMNANT_LINE, 0); }
		public List<BreakContext> break_() {
			return getRuleContexts(BreakContext.class);
		}
		public BreakContext break_(int i) {
			return getRuleContext(BreakContext.class,i);
		}
		public SuffixContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_suffix; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterSuffix(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitSuffix(this);
		}
	}

	public final SuffixContext suffix() throws RecognitionException {
		SuffixContext _localctx = new SuffixContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_suffix);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(136);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==REMNANT_VERSE) {
				{
				setState(135);
				match(REMNANT_VERSE);
				}
			}

			setState(139);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==REMNANT_LINE) {
				{
				setState(138);
				match(REMNANT_LINE);
				}
			}

			setState(144);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 448L) != 0)) {
				{
				{
				setState(141);
				break_();
				}
				}
				setState(146);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AltReferenceContext extends ParserRuleContext {
		public TerminalNode VERSE_MARKER() { return getToken(MESParser.VERSE_MARKER, 0); }
		public List<TerminalNode> DIGIT() { return getTokens(MESParser.DIGIT); }
		public TerminalNode DIGIT(int i) {
			return getToken(MESParser.DIGIT, i);
		}
		public AltReferenceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_altReference; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterAltReference(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitAltReference(this);
		}
	}

	public final AltReferenceContext altReference() throws RecognitionException {
		AltReferenceContext _localctx = new AltReferenceContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_altReference);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(147);
			match(VERSE_MARKER);
			setState(149); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(148);
				match(DIGIT);
				}
				}
				setState(151); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==DIGIT );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BreakContext extends ParserRuleContext {
		public TerminalNode BREAK_PAGE() { return getToken(MESParser.BREAK_PAGE, 0); }
		public TerminalNode BREAK_COLUMN() { return getToken(MESParser.BREAK_COLUMN, 0); }
		public TerminalNode BREAK_LINE() { return getToken(MESParser.BREAK_LINE, 0); }
		public List<TerminalNode> DIGIT() { return getTokens(MESParser.DIGIT); }
		public TerminalNode DIGIT(int i) {
			return getToken(MESParser.DIGIT, i);
		}
		public BreakContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_break; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterBreak(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitBreak(this);
		}
	}

	public final BreakContext break_() throws RecognitionException {
		BreakContext _localctx = new BreakContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_break);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(153);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 448L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(157);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==DIGIT) {
				{
				{
				setState(154);
				match(DIGIT);
				}
				}
				setState(159);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WordAttributeContext extends ParserRuleContext {
		public VidContext vid() {
			return getRuleContext(VidContext.class,0);
		}
		public TerminalNode SUPPLIED() { return getToken(MESParser.SUPPLIED, 0); }
		public AbbreviationContext abbreviation() {
			return getRuleContext(AbbreviationContext.class,0);
		}
		public WordAttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_wordAttribute; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterWordAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitWordAttribute(this);
		}
	}

	public final WordAttributeContext wordAttribute() throws RecognitionException {
		WordAttributeContext _localctx = new WordAttributeContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_wordAttribute);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(161);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==POSITIVE || _la==NEGATIVE) {
				{
				setState(160);
				vid();
				}
			}

			setState(164);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SUPPLIED) {
				{
				setState(163);
				match(SUPPLIED);
				}
			}

			setState(167);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NOMINA_SACRA || _la==NUMERIC_VALUE) {
				{
				setState(166);
				abbreviation();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AbbreviationContext extends ParserRuleContext {
		public TerminalNode NOMINA_SACRA() { return getToken(MESParser.NOMINA_SACRA, 0); }
		public TerminalNode NUMERIC_VALUE() { return getToken(MESParser.NUMERIC_VALUE, 0); }
		public AbbreviationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_abbreviation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterAbbreviation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitAbbreviation(this);
		}
	}

	public final AbbreviationContext abbreviation() throws RecognitionException {
		AbbreviationContext _localctx = new AbbreviationContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_abbreviation);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(169);
			_la = _input.LA(1);
			if ( !(_la==NOMINA_SACRA || _la==NUMERIC_VALUE) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VidContext extends ParserRuleContext {
		public TerminalNode POSITIVE() { return getToken(MESParser.POSITIVE, 0); }
		public TerminalNode NEGATIVE() { return getToken(MESParser.NEGATIVE, 0); }
		public VidContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vid; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterVid(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitVid(this);
		}
	}

	public final VidContext vid() throws RecognitionException {
		VidContext _localctx = new VidContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_vid);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(171);
			_la = _input.LA(1);
			if ( !(_la==POSITIVE || _la==NEGATIVE) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CorrectionContext extends ParserRuleContext {
		public List<TerminalNode> DIGIT() { return getTokens(MESParser.DIGIT); }
		public TerminalNode DIGIT(int i) {
			return getToken(MESParser.DIGIT, i);
		}
		public List<EditContext> edit() {
			return getRuleContexts(EditContext.class);
		}
		public EditContext edit(int i) {
			return getRuleContext(EditContext.class,i);
		}
		public List<TerminalNode> SPACE() { return getTokens(MESParser.SPACE); }
		public TerminalNode SPACE(int i) {
			return getToken(MESParser.SPACE, i);
		}
		public List<TerminalNode> CORRECTOR() { return getTokens(MESParser.CORRECTOR); }
		public TerminalNode CORRECTOR(int i) {
			return getToken(MESParser.CORRECTOR, i);
		}
		public CorrectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_correction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterCorrection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitCorrection(this);
		}
	}

	public final CorrectionContext correction() throws RecognitionException {
		CorrectionContext _localctx = new CorrectionContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_correction);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(173);
			match(DIGIT);
			setState(174);
			edit();
			setState(180);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,21,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(175);
					match(SPACE);
					setState(176);
					match(DIGIT);
					setState(177);
					edit();
					}
					} 
				}
				setState(182);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,21,_ctx);
			}
			setState(188);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,22,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(183);
					match(SPACE);
					setState(184);
					match(CORRECTOR);
					setState(185);
					edit();
					}
					} 
				}
				setState(190);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,22,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EditContext extends ParserRuleContext {
		public TerminalNode OPEN() { return getToken(MESParser.OPEN, 0); }
		public TerminalNode CLOSED() { return getToken(MESParser.CLOSED, 0); }
		public WordsContext words() {
			return getRuleContext(WordsContext.class,0);
		}
		public EditContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_edit; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).enterEdit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MESListener ) ((MESListener)listener).exitEdit(this);
		}
	}

	public final EditContext edit() throws RecognitionException {
		EditContext _localctx = new EditContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_edit);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(191);
			match(OPEN);
			setState(193);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 327648L) != 0)) {
				{
				setState(192);
				words();
				}
			}

			setState(195);
			match(CLOSED);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0015\u00c6\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007"+
		"\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007"+
		"\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007"+
		"\u0015\u0002\u0016\u0007\u0016\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0001\u0005\u00013\b\u0001\n\u0001\f\u00016\t\u0001\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0003\u0002<\b\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0005\u0007R\b\u0007\n\u0007\f\u0007U\t\u0007\u0001\b\u0001\b\u0003"+
		"\bY\b\b\u0001\t\u0001\t\u0003\t]\b\t\u0001\n\u0001\n\u0001\n\u0005\nb"+
		"\b\n\n\n\f\ne\t\n\u0001\u000b\u0001\u000b\u0001\u000b\u0004\u000bj\b\u000b"+
		"\u000b\u000b\f\u000bk\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0003\f"+
		"r\b\f\u0001\f\u0003\fu\b\f\u0001\r\u0001\r\u0001\u000e\u0003\u000ez\b"+
		"\u000e\u0001\u000e\u0005\u000e}\b\u000e\n\u000e\f\u000e\u0080\t\u000e"+
		"\u0001\u000e\u0003\u000e\u0083\b\u000e\u0001\u000e\u0003\u000e\u0086\b"+
		"\u000e\u0001\u000f\u0003\u000f\u0089\b\u000f\u0001\u000f\u0003\u000f\u008c"+
		"\b\u000f\u0001\u000f\u0005\u000f\u008f\b\u000f\n\u000f\f\u000f\u0092\t"+
		"\u000f\u0001\u0010\u0001\u0010\u0004\u0010\u0096\b\u0010\u000b\u0010\f"+
		"\u0010\u0097\u0001\u0011\u0001\u0011\u0005\u0011\u009c\b\u0011\n\u0011"+
		"\f\u0011\u009f\t\u0011\u0001\u0012\u0003\u0012\u00a2\b\u0012\u0001\u0012"+
		"\u0003\u0012\u00a5\b\u0012\u0001\u0012\u0003\u0012\u00a8\b\u0012\u0001"+
		"\u0013\u0001\u0013\u0001\u0014\u0001\u0014\u0001\u0015\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0005\u0015\u00b3\b\u0015\n\u0015\f\u0015"+
		"\u00b6\t\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0005\u0015\u00bb\b"+
		"\u0015\n\u0015\f\u0015\u00be\t\u0015\u0001\u0016\u0001\u0016\u0003\u0016"+
		"\u00c2\b\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0000\u0000\u0017\u0000"+
		"\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c"+
		"\u001e \"$&(*,\u0000\u0004\u0001\u0000\u0010\u0011\u0001\u0000\u0006\b"+
		"\u0001\u0000\u000e\u000f\u0001\u0000\u000b\f\u00c6\u0000.\u0001\u0000"+
		"\u0000\u0000\u00024\u0001\u0000\u0000\u0000\u00047\u0001\u0000\u0000\u0000"+
		"\u0006?\u0001\u0000\u0000\u0000\bC\u0001\u0000\u0000\u0000\nF\u0001\u0000"+
		"\u0000\u0000\fJ\u0001\u0000\u0000\u0000\u000eN\u0001\u0000\u0000\u0000"+
		"\u0010X\u0001\u0000\u0000\u0000\u0012Z\u0001\u0000\u0000\u0000\u0014^"+
		"\u0001\u0000\u0000\u0000\u0016f\u0001\u0000\u0000\u0000\u0018t\u0001\u0000"+
		"\u0000\u0000\u001av\u0001\u0000\u0000\u0000\u001cy\u0001\u0000\u0000\u0000"+
		"\u001e\u0088\u0001\u0000\u0000\u0000 \u0093\u0001\u0000\u0000\u0000\""+
		"\u0099\u0001\u0000\u0000\u0000$\u00a1\u0001\u0000\u0000\u0000&\u00a9\u0001"+
		"\u0000\u0000\u0000(\u00ab\u0001\u0000\u0000\u0000*\u00ad\u0001\u0000\u0000"+
		"\u0000,\u00bf\u0001\u0000\u0000\u0000./\u0003\u0002\u0001\u0000/0\u0005"+
		"\u0000\u0000\u00010\u0001\u0001\u0000\u0000\u000013\u0003\u0004\u0002"+
		"\u000021\u0001\u0000\u0000\u000036\u0001\u0000\u0000\u000042\u0001\u0000"+
		"\u0000\u000045\u0001\u0000\u0000\u00005\u0003\u0001\u0000\u0000\u0000"+
		"64\u0001\u0000\u0000\u000078\u0003\u0006\u0003\u00008;\u0005\u0003\u0000"+
		"\u00009<\u0003\u000e\u0007\u0000:<\u0003\u0012\t\u0000;9\u0001\u0000\u0000"+
		"\u0000;:\u0001\u0000\u0000\u0000<=\u0001\u0000\u0000\u0000=>\u0005\u0001"+
		"\u0000\u0000>\u0005\u0001\u0000\u0000\u0000?@\u0003\b\u0004\u0000@A\u0003"+
		"\n\u0005\u0000AB\u0003\f\u0006\u0000B\u0007\u0001\u0000\u0000\u0000CD"+
		"\u0005\u0004\u0000\u0000DE\u0005\u0004\u0000\u0000E\t\u0001\u0000\u0000"+
		"\u0000FG\u0005\u0004\u0000\u0000GH\u0005\u0004\u0000\u0000HI\u0005\u0004"+
		"\u0000\u0000I\u000b\u0001\u0000\u0000\u0000JK\u0005\u0004\u0000\u0000"+
		"KL\u0005\u0004\u0000\u0000LM\u0005\u0004\u0000\u0000M\r\u0001\u0000\u0000"+
		"\u0000NS\u0003\u0010\b\u0000OP\u0005\u0002\u0000\u0000PR\u0003\u0010\b"+
		"\u0000QO\u0001\u0000\u0000\u0000RU\u0001\u0000\u0000\u0000SQ\u0001\u0000"+
		"\u0000\u0000ST\u0001\u0000\u0000\u0000T\u000f\u0001\u0000\u0000\u0000"+
		"US\u0001\u0000\u0000\u0000VY\u0003\u0016\u000b\u0000WY\u0003*\u0015\u0000"+
		"XV\u0001\u0000\u0000\u0000XW\u0001\u0000\u0000\u0000Y\u0011\u0001\u0000"+
		"\u0000\u0000Z\\\u0003(\u0014\u0000[]\u0005\r\u0000\u0000\\[\u0001\u0000"+
		"\u0000\u0000\\]\u0001\u0000\u0000\u0000]\u0013\u0001\u0000\u0000\u0000"+
		"^c\u0003\u0016\u000b\u0000_`\u0005\u0002\u0000\u0000`b\u0003\u0016\u000b"+
		"\u0000a_\u0001\u0000\u0000\u0000be\u0001\u0000\u0000\u0000ca\u0001\u0000"+
		"\u0000\u0000cd\u0001\u0000\u0000\u0000d\u0015\u0001\u0000\u0000\u0000"+
		"ec\u0001\u0000\u0000\u0000fg\u0003\u001c\u000e\u0000gi\u0003$\u0012\u0000"+
		"hj\u0003\u0018\f\u0000ih\u0001\u0000\u0000\u0000jk\u0001\u0000\u0000\u0000"+
		"ki\u0001\u0000\u0000\u0000kl\u0001\u0000\u0000\u0000lm\u0001\u0000\u0000"+
		"\u0000mn\u0003\u001e\u000f\u0000n\u0017\u0001\u0000\u0000\u0000oq\u0005"+
		"\u0012\u0000\u0000pr\u0003\u001a\r\u0000qp\u0001\u0000\u0000\u0000qr\u0001"+
		"\u0000\u0000\u0000ru\u0001\u0000\u0000\u0000su\u0003\"\u0011\u0000to\u0001"+
		"\u0000\u0000\u0000ts\u0001\u0000\u0000\u0000u\u0019\u0001\u0000\u0000"+
		"\u0000vw\u0007\u0000\u0000\u0000w\u001b\u0001\u0000\u0000\u0000xz\u0003"+
		" \u0010\u0000yx\u0001\u0000\u0000\u0000yz\u0001\u0000\u0000\u0000z~\u0001"+
		"\u0000\u0000\u0000{}\u0003\"\u0011\u0000|{\u0001\u0000\u0000\u0000}\u0080"+
		"\u0001\u0000\u0000\u0000~|\u0001\u0000\u0000\u0000~\u007f\u0001\u0000"+
		"\u0000\u0000\u007f\u0082\u0001\u0000\u0000\u0000\u0080~\u0001\u0000\u0000"+
		"\u0000\u0081\u0083\u0005\t\u0000\u0000\u0082\u0081\u0001\u0000\u0000\u0000"+
		"\u0082\u0083\u0001\u0000\u0000\u0000\u0083\u0085\u0001\u0000\u0000\u0000"+
		"\u0084\u0086\u0005\n\u0000\u0000\u0085\u0084\u0001\u0000\u0000\u0000\u0085"+
		"\u0086\u0001\u0000\u0000\u0000\u0086\u001d\u0001\u0000\u0000\u0000\u0087"+
		"\u0089\u0005\n\u0000\u0000\u0088\u0087\u0001\u0000\u0000\u0000\u0088\u0089"+
		"\u0001\u0000\u0000\u0000\u0089\u008b\u0001\u0000\u0000\u0000\u008a\u008c"+
		"\u0005\t\u0000\u0000\u008b\u008a\u0001\u0000\u0000\u0000\u008b\u008c\u0001"+
		"\u0000\u0000\u0000\u008c\u0090\u0001\u0000\u0000\u0000\u008d\u008f\u0003"+
		"\"\u0011\u0000\u008e\u008d\u0001\u0000\u0000\u0000\u008f\u0092\u0001\u0000"+
		"\u0000\u0000\u0090\u008e\u0001\u0000\u0000\u0000\u0090\u0091\u0001\u0000"+
		"\u0000\u0000\u0091\u001f\u0001\u0000\u0000\u0000\u0092\u0090\u0001\u0000"+
		"\u0000\u0000\u0093\u0095\u0005\u0005\u0000\u0000\u0094\u0096\u0005\u0004"+
		"\u0000\u0000\u0095\u0094\u0001\u0000\u0000\u0000\u0096\u0097\u0001\u0000"+
		"\u0000\u0000\u0097\u0095\u0001\u0000\u0000\u0000\u0097\u0098\u0001\u0000"+
		"\u0000\u0000\u0098!\u0001\u0000\u0000\u0000\u0099\u009d\u0007\u0001\u0000"+
		"\u0000\u009a\u009c\u0005\u0004\u0000\u0000\u009b\u009a\u0001\u0000\u0000"+
		"\u0000\u009c\u009f\u0001\u0000\u0000\u0000\u009d\u009b\u0001\u0000\u0000"+
		"\u0000\u009d\u009e\u0001\u0000\u0000\u0000\u009e#\u0001\u0000\u0000\u0000"+
		"\u009f\u009d\u0001\u0000\u0000\u0000\u00a0\u00a2\u0003(\u0014\u0000\u00a1"+
		"\u00a0\u0001\u0000\u0000\u0000\u00a1\u00a2\u0001\u0000\u0000\u0000\u00a2"+
		"\u00a4\u0001\u0000\u0000\u0000\u00a3\u00a5\u0005\r\u0000\u0000\u00a4\u00a3"+
		"\u0001\u0000\u0000\u0000\u00a4\u00a5\u0001\u0000\u0000\u0000\u00a5\u00a7"+
		"\u0001\u0000\u0000\u0000\u00a6\u00a8\u0003&\u0013\u0000\u00a7\u00a6\u0001"+
		"\u0000\u0000\u0000\u00a7\u00a8\u0001\u0000\u0000\u0000\u00a8%\u0001\u0000"+
		"\u0000\u0000\u00a9\u00aa\u0007\u0002\u0000\u0000\u00aa\'\u0001\u0000\u0000"+
		"\u0000\u00ab\u00ac\u0007\u0003\u0000\u0000\u00ac)\u0001\u0000\u0000\u0000"+
		"\u00ad\u00ae\u0005\u0004\u0000\u0000\u00ae\u00b4\u0003,\u0016\u0000\u00af"+
		"\u00b0\u0005\u0002\u0000\u0000\u00b0\u00b1\u0005\u0004\u0000\u0000\u00b1"+
		"\u00b3\u0003,\u0016\u0000\u00b2\u00af\u0001\u0000\u0000\u0000\u00b3\u00b6"+
		"\u0001\u0000\u0000\u0000\u00b4\u00b2\u0001\u0000\u0000\u0000\u00b4\u00b5"+
		"\u0001\u0000\u0000\u0000\u00b5\u00bc\u0001\u0000\u0000\u0000\u00b6\u00b4"+
		"\u0001\u0000\u0000\u0000\u00b7\u00b8\u0005\u0002\u0000\u0000\u00b8\u00b9"+
		"\u0005\u0013\u0000\u0000\u00b9\u00bb\u0003,\u0016\u0000\u00ba\u00b7\u0001"+
		"\u0000\u0000\u0000\u00bb\u00be\u0001\u0000\u0000\u0000\u00bc\u00ba\u0001"+
		"\u0000\u0000\u0000\u00bc\u00bd\u0001\u0000\u0000\u0000\u00bd+\u0001\u0000"+
		"\u0000\u0000\u00be\u00bc\u0001\u0000\u0000\u0000\u00bf\u00c1\u0005\u0014"+
		"\u0000\u0000\u00c0\u00c2\u0003\u0014\n\u0000\u00c1\u00c0\u0001\u0000\u0000"+
		"\u0000\u00c1\u00c2\u0001\u0000\u0000\u0000\u00c2\u00c3\u0001\u0000\u0000"+
		"\u0000\u00c3\u00c4\u0005\u0015\u0000\u0000\u00c4-\u0001\u0000\u0000\u0000"+
		"\u00184;SX\\ckqty~\u0082\u0085\u0088\u008b\u0090\u0097\u009d\u00a1\u00a4"+
		"\u00a7\u00b4\u00bc\u00c1";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}