package kadai_021;

import java.util.HashMap;

public class Dictionnary_Chapter21 {
	
	HashMap<String, String> fruitsMap = new HashMap<String, String>();
	
	public Dictionnary_Chapter21() {
		fruitsMap.put("apple","りんご");
		fruitsMap.put("peach", "桃");
		fruitsMap.put("banana", "バナナ");
		fruitsMap.put("lemon", "レモン");
		fruitsMap.put("pear", "梨");
		fruitsMap.put("kiwi", "キウィ");
		fruitsMap.put("strawberry", "いちご");
		fruitsMap.put("grape", "ぶどう");
		fruitsMap.put("muscat", "マスカット");
		fruitsMap.put("cherry", "さくらんぼ");
	}
	
	public void research(String fruits) {
		if (fruitsMap.containsKey(fruits) == true) {
			System.out.println(fruits + "の意味は" + fruitsMap.get(fruits));
		} else {
			System.out.println(fruits + "は辞書に存在しません");
		}
	}
}
