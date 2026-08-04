package kadai_021;

import java.util.HashMap;

public class Dictionary_Chapter21 {
	
	HashMap<String, String> fruitsMap = new HashMap<String, String>();
	
	public Dictionary_Chapter21() {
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
	
	public void research(String[] fruits) {
		
		for (int i = 0; i < fruits.length; i++) {
			if (fruitsMap.containsKey(fruits[i]) == true) {
				System.out.println(fruits[i] + "の意味は" + fruitsMap.get(fruits[i]));
			} else {
				System.out.println(fruits[i] + "は辞書に存在しません");
			}
		}
	}
}
