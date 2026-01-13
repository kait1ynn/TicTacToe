// Tutorial from The Sever Side
public class TicTacToe{
	public static void main(String[] args){
		char[] board = {'1','2','3','4','5','6','7','8','9'}; // Blank board
		var numberOfSquaresPlayed = 0;
		var whoseTurnItIs = 'x';
		System.out.print("Welcome to TicTacToe! Press the enter key to begin");
		try{
			System.in.read();
		} catch (Exception e) {}
		while (numberOfSquaresPlayed < 9){ // Get user input and update board
			printTheBoard(board);
			System.out.printf("Choose a square player %s: ", whoseTurnItIs);
			new java.util.Scanner(System.in);
			var input = 0;
			
			/*
			while(true){
				try{
					var scanner = new java.util.Scanner(System.in);
					input = scanner.nextInt();
					break;
				} catch (Exception e) {
					System.out.print("Invalid input. Please enter an integer");
				}


			}
			*/
			input = correctValue(input, board);
			//var scanner = new java.util.Scanner(System.in);
			//var input = scanner.nextInt();
			board[input-1] = whoseTurnItIs;




			// Possible solutions
			if ( (board[0] + board[1] + board[2] == (whoseTurnItIs*3)) // first row
				||(board[3] + board[4] + board[5] == (whoseTurnItIs*3)) // second row
				||(board[6] + board[7] + board[8] == (whoseTurnItIs*3)) // third row

				||(board[0] + board[3] + board[6] == (whoseTurnItIs*3)) // first col
				||(board[1] + board[4] + board[7] == (whoseTurnItIs*3)) // second col
				||(board[2] + board[5] + board[8] == (whoseTurnItIs*3)) // third col

				||(board[0] + board[4] + board[8] == (whoseTurnItIs*3)) // \ dig
				||(board[2] + board[4] + board[6] == (whoseTurnItIs*3)) // / dig
			)
			{
				printTheBoard(board);
				System.out.printf("Congrats player %s! You win the game", whoseTurnItIs);
				break;
			} else {
				numberOfSquaresPlayed++;
				whoseTurnItIs = (whoseTurnItIs == 'x') ? 'o' : 'x';
			}
			
		}

		if (numberOfSquaresPlayed==9){
			printTheBoard(board);
			System.out.println("Looks like it's the cat's game!");
		} 
	}
	private static void printTheBoard(char[] board){ // Create board
		System.out.println();
		System.out.println(" "+board[0]+" | "+board[1]+" | "+board[2]);
		System.out.println("---+---+---");
		System.out.println(" "+board[3]+" | "+board[4]+" | "+board[5]);
		System.out.println("---+---+---");
		System.out.println(" "+board[6]+" | "+board[7]+" | "+board[8]);
		System.out.println();
	}

	public static int correctValue(int input, char[] board){
		var flag1 = false;
		var flag2 = false;
		var flag3 = false;
		while(true){
			try{ // Input is a digit
				var scanner = new java.util.Scanner(System.in);
				input = scanner.nextInt();
				flag1 = true;
			} catch (Exception e) {
				flag1 = false;
				System.out.print("Invalid input. Please enter an integer: ");
			}

			if ((input<1 || input>9) && flag1){ // Input is between 1 and 9
				flag2 = false;
				System.out.print("Invalid input. Please enter a integer between 1 and 9: ");
			} else {
				flag2 = true;
			}

			if (flag1 && flag2){
				if (Character.isDigit(board[input-1])){ // Input is not at a already claimed location
					flag3 = true;
				} else {
					flag3 = false;
					System.out.print("That spot has already been claimed. Please choose a new location: ");
				}
			}

			if (flag1 && flag2 && flag3){
				break;
			}

		}
		return input;
	}

}