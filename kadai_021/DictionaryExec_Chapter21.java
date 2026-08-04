package kadai_021;

public class DictionaryExec_Chapter21 {

	public static void main(String[] args) {
		Dictionnary_Chapter21 d = new Dictionnary_Chapter21();
		
		String[] fruitsEnglishword = {"apple", "banana", "grape", "orange"};
		
		for (int i = 0; i < fruitsEnglishword.length; i++) {
			d.research(fruitsEnglishword[i]);
		}
	}

}
