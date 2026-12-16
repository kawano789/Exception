import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Chapter16_02 {
	public static void main(String[] args) {
		// コンソールに入力された内容をファイルに出力するという処理を作成します。
		System.out.println("日記をつけます。");
		System.out.println("本日のコメントを入力してください");
		Scanner sc = new Scanner(System.in);
		
		/*
		 * TODO: 調べながら入力された値をファイルに出力してください。
		 * ※ 複数行登録したら改行して、書き込みできるようにしてください。
		 * 出力ファイル名 :diary.txt
		 * 出力場所 :任意の場所（どこでもOK）
		 */
		try (BufferedWriter br = new BufferedWriter(new FileWriter("diary.txt", true))) {
			while (true) {
			String input = sc.nextLine();
			if (input.equals("end")) {
				break;
			}
			br.write(input);
			br.newLine();
		}

		} catch (IOException e) {
			System.out.println("エラー");
		}
	}
}
