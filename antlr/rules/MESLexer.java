// Generated from MES.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class MESLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		NEWLINE=1, SPACE=2, DIGIT=3, VERSE_MARKER=4, BREAK_PAGE=5, BREAK_COLUMN=6, 
		BREAK_LINE=7, REMNANT_LINE=8, REMNANT_VERSE=9, POSITIVE=10, NEGATIVE=11, 
		SUPPLIED=12, NOMINA_SACRA=13, NUMERIC_VALUE=14, DAMAGED=15, MISSING=16, 
		LETTER=17, ORIGINAL=18, CORRECTOR=19, OPEN=20, CLOSED=21;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"NEWLINE", "SPACE", "DIGIT", "VERSE_MARKER", "BREAK_PAGE", "BREAK_COLUMN", 
			"BREAK_LINE", "REMNANT_LINE", "REMNANT_VERSE", "POSITIVE", "NEGATIVE", 
			"SUPPLIED", "NOMINA_SACRA", "NUMERIC_VALUE", "DAMAGED", "MISSING", "LETTER", 
			"ORIGINAL", "CORRECTOR", "OPEN", "CLOSED"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, "' '", null, "'\\u22C4'", "'\\'", "'|'", "'/'", "'&'", "'*'", 
			"'+'", "'-'", "'~'", "'='", "'$'", "'%'", "'^'", null, "'x'", null, "'{'", 
			"'}'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "NEWLINE", "SPACE", "DIGIT", "VERSE_MARKER", "BREAK_PAGE", "BREAK_COLUMN", 
			"BREAK_LINE", "REMNANT_LINE", "REMNANT_VERSE", "POSITIVE", "NEGATIVE", 
			"SUPPLIED", "NOMINA_SACRA", "NUMERIC_VALUE", "DAMAGED", "MISSING", "LETTER", 
			"ORIGINAL", "CORRECTOR", "OPEN", "CLOSED"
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


	public MESLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "MES.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u0015Y\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b"+
		"\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002"+
		"\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002"+
		"\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0001"+
		"\u0000\u0003\u0000-\b\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001"+
		"\u0001\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0004\u0001"+
		"\u0004\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0007\u0001"+
		"\u0007\u0001\b\u0001\b\u0001\t\u0001\t\u0001\n\u0001\n\u0001\u000b\u0001"+
		"\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000f"+
		"\u0001\u000f\u0001\u0010\u0003\u0010P\b\u0010\u0001\u0011\u0001\u0011"+
		"\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0001\u0014\u0001\u0014"+
		"\u0000\u0000\u0015\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005"+
		"\u000b\u0006\r\u0007\u000f\b\u0011\t\u0013\n\u0015\u000b\u0017\f\u0019"+
		"\r\u001b\u000e\u001d\u000f\u001f\u0010!\u0011#\u0012%\u0013\'\u0014)\u0015"+
		"\u0001\u0000\u0003\u0001\u000009\t\u0000\u00af\u00af\u0375\u0375\u03b1"+
		"\u03c9\u03d7\u03d7\u03db\u03db\u03df\u03df\u2ce8\u2ce8\u8000\ue001\u8000"+
		"\ue001\u8000\ufffd\u8000\ufffd\u0001\u0000acY\u0000\u0001\u0001\u0000"+
		"\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000"+
		"\u0000\u0000\u0000\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000"+
		"\u0000\u0000\u000b\u0001\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000"+
		"\u0000\u000f\u0001\u0000\u0000\u0000\u0000\u0011\u0001\u0000\u0000\u0000"+
		"\u0000\u0013\u0001\u0000\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000"+
		"\u0000\u0017\u0001\u0000\u0000\u0000\u0000\u0019\u0001\u0000\u0000\u0000"+
		"\u0000\u001b\u0001\u0000\u0000\u0000\u0000\u001d\u0001\u0000\u0000\u0000"+
		"\u0000\u001f\u0001\u0000\u0000\u0000\u0000!\u0001\u0000\u0000\u0000\u0000"+
		"#\u0001\u0000\u0000\u0000\u0000%\u0001\u0000\u0000\u0000\u0000\'\u0001"+
		"\u0000\u0000\u0000\u0000)\u0001\u0000\u0000\u0000\u0001,\u0001\u0000\u0000"+
		"\u0000\u00030\u0001\u0000\u0000\u0000\u00052\u0001\u0000\u0000\u0000\u0007"+
		"4\u0001\u0000\u0000\u0000\t6\u0001\u0000\u0000\u0000\u000b8\u0001\u0000"+
		"\u0000\u0000\r:\u0001\u0000\u0000\u0000\u000f<\u0001\u0000\u0000\u0000"+
		"\u0011>\u0001\u0000\u0000\u0000\u0013@\u0001\u0000\u0000\u0000\u0015B"+
		"\u0001\u0000\u0000\u0000\u0017D\u0001\u0000\u0000\u0000\u0019F\u0001\u0000"+
		"\u0000\u0000\u001bH\u0001\u0000\u0000\u0000\u001dJ\u0001\u0000\u0000\u0000"+
		"\u001fL\u0001\u0000\u0000\u0000!O\u0001\u0000\u0000\u0000#Q\u0001\u0000"+
		"\u0000\u0000%S\u0001\u0000\u0000\u0000\'U\u0001\u0000\u0000\u0000)W\u0001"+
		"\u0000\u0000\u0000+-\u0005\r\u0000\u0000,+\u0001\u0000\u0000\u0000,-\u0001"+
		"\u0000\u0000\u0000-.\u0001\u0000\u0000\u0000./\u0005\n\u0000\u0000/\u0002"+
		"\u0001\u0000\u0000\u000001\u0005 \u0000\u00001\u0004\u0001\u0000\u0000"+
		"\u000023\u0007\u0000\u0000\u00003\u0006\u0001\u0000\u0000\u000045\u0005"+
		"\u22c4\u0000\u00005\b\u0001\u0000\u0000\u000067\u0005\\\u0000\u00007\n"+
		"\u0001\u0000\u0000\u000089\u0005|\u0000\u00009\f\u0001\u0000\u0000\u0000"+
		":;\u0005/\u0000\u0000;\u000e\u0001\u0000\u0000\u0000<=\u0005&\u0000\u0000"+
		"=\u0010\u0001\u0000\u0000\u0000>?\u0005*\u0000\u0000?\u0012\u0001\u0000"+
		"\u0000\u0000@A\u0005+\u0000\u0000A\u0014\u0001\u0000\u0000\u0000BC\u0005"+
		"-\u0000\u0000C\u0016\u0001\u0000\u0000\u0000DE\u0005~\u0000\u0000E\u0018"+
		"\u0001\u0000\u0000\u0000FG\u0005=\u0000\u0000G\u001a\u0001\u0000\u0000"+
		"\u0000HI\u0005$\u0000\u0000I\u001c\u0001\u0000\u0000\u0000JK\u0005%\u0000"+
		"\u0000K\u001e\u0001\u0000\u0000\u0000LM\u0005^\u0000\u0000M \u0001\u0000"+
		"\u0000\u0000NP\u0007\u0001\u0000\u0000ON\u0001\u0000\u0000\u0000P\"\u0001"+
		"\u0000\u0000\u0000QR\u0005x\u0000\u0000R$\u0001\u0000\u0000\u0000ST\u0007"+
		"\u0002\u0000\u0000T&\u0001\u0000\u0000\u0000UV\u0005{\u0000\u0000V(\u0001"+
		"\u0000\u0000\u0000WX\u0005}\u0000\u0000X*\u0001\u0000\u0000\u0000\u0003"+
		"\u0000,O\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}