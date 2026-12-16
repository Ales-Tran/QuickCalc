package main;

import javafx.scene.control.TextField;


//imports that were used to make the game
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import java.util.Random;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;

public class QuickCalcGUI extends Application{

	//private variables used for variables with no fixed value
	private Label questionLabel;
	private int correctAnswer;
	private int questionCount = 0;
	private int score;
	private int timer = 60;
	private int maxNumber = 20;
	
	//main method
	public static void main(String[] args) {
		launch(args);
	}


	@Override
	public void start(Stage primaryStage) {
		//all the objects made to create the game
		VBox layout = new VBox(15);
		Label title = new Label("Quick Calc");
		Button start = new Button("Start Game");
		Button instructions = new Button("Instructions");
		Button exit = new Button("Exit");
		Button backButton = new Button("Back");
		TextField answerBox = new TextField();
		Button submit = new Button("Submit");
		Label feedback = new Label();
		Button restart = new Button("Restart Game");
		Label timerLabel = new Label("Timer: 60");
		Label difficulty = new Label("Select Difficulty");
		
		//the components of the title screen
		title.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");
		layout.getChildren().addAll(title, start, instructions, exit);
		layout.setAlignment(Pos.CENTER);
		
		//shows the window of the game
		Scene scene = new Scene(layout, 400, 300);
		
		//sets the title screen
		primaryStage.setScene(scene);
		primaryStage.setTitle("Quick Calc");
		primaryStage.show();
		
		//this section sets the difficulty, these have the buttons
		Button easy = new Button("Easy");
		Button medium = new Button("Medium");
		Button hard = new Button("Hard");
		Label finalComment = new Label("");
		
		//this displays the difficulty screen
		VBox difficultyLayout = new VBox(15);
		difficultyLayout.setAlignment(Pos.CENTER);
		difficultyLayout.getChildren().addAll(
				difficulty, easy, medium, hard);
		Scene difficultyScene = new Scene(difficultyLayout, 400, 300);		
		
		//this sets the layout of the screens and the variables
		VBox gameLayout = new VBox(15);
		gameLayout.setAlignment(Pos.CENTER);
		questionLabel = new Label("");
		gameLayout.getChildren().add(questionLabel);
		gameLayout.getChildren().add(answerBox);
		gameLayout.getChildren().add(submit);
		gameLayout.getChildren().add(feedback);
		gameLayout.getChildren().add(restart);
		gameLayout.getChildren().add(timerLabel);
		gameLayout.getChildren().add(finalComment);
		
		Timeline countdown = new Timeline();
		KeyFrame keyFrame = new KeyFrame(
			Duration.seconds(1),
			e -> {
				timer--;
				timerLabel.setText("Timer " + timer);
				if(timer <= 0) {
					countdown.stop();
					feedback.setText("Time's up! Your score: " + score + "/10");
					answerBox.setDisable(true);
					submit.setDisable(true);
				}
			}
		);
		countdown.getKeyFrames().add(keyFrame);
		countdown.setCycleCount(Timeline.INDEFINITE);
		
		Scene gameScene = new Scene(gameLayout, 400, 300);
		start.setOnAction(e -> {
			generateQuestion();
			primaryStage.setScene(difficultyScene);
			countdown.play();
		});
		submit.setOnAction(e -> {
			
		try {
			//displays the player's answer when typed
			int playerAnswer = Integer.parseInt(answerBox.getText());
			//checks if the answer is correct and increments score
			if(playerAnswer == correctAnswer) {
				score++;
				feedback.setText("Correct!");
			} 
			else {
				feedback.setText("Incorrect.");
			}
			answerBox.clear();
			questionCount++;
			
			//checks how many questions are left until it hits 10
			if(questionCount < 10) {
				generateQuestion();
			}
			else { 
			//ends the game once the player answers 10 questions
			//comments displayed based on performance
				feedback.setText("Game Over! Your score: " + score + "/10");
				answerBox.setDisable(true);
				submit.setDisable(true);
				countdown.stop();
				switch (score / 2) {
				
				case 5:
					finalComment.setText("Exceptional!");
					break;
				
				
				case 4:
					finalComment.setText("Pretty good!");
					break;
					
				case 3:
					finalComment.setText("Good effort.");
					break;
					
				case 2:
					finalComment.setText("Could be worse.");
					break;
					
				case 1:
					finalComment.setText("A bit tired?");
					break;
					
				case 0:
					finalComment.setText("Practice more!");
					break;
				}
			}
		}
				
		//catches error if answer is not just numbers
		catch (NumberFormatException error) {
			feedback.setText("No letters or empty box!");	
		}
			
		});
		
		//what executes if easy button is clicked
		easy.setOnAction(e -> {
			timer = 60;
			timerLabel.setText("Time: " + timer);
			questionCount = 0;
			score = 0;
			maxNumber = 10;
			generateQuestion();
			countdown.play();
			primaryStage.setScene(gameScene);
		});
		
		//what executes if medium button is clicked
		medium.setOnAction(e -> {
			timer = 45;
			timerLabel.setText("Time: " + timer);
			questionCount = 0;
			score = 0;
			maxNumber = 20;
			generateQuestion();
			countdown.play();
			primaryStage.setScene(gameScene);
		});
		
		//what executes if hard button is clicked
		hard.setOnAction(e -> {
			timer = 30;
			timerLabel.setText("Time: " + timer);
			questionCount = 0;
			score = 0;
			maxNumber = 50;
			generateQuestion();
			countdown.play();
			primaryStage.setScene(gameScene);
		});
		
		//this displays the instructions of the game
		VBox instructionsLayout = new VBox(15);
		Label instructionsText = new Label("==============================\n" + 
		"        		 INSTRUCTIONS\n" + "==============================\n" + "		Welcome to Quick Calc!\n" +
		"	     Solve some math problems.\n" + "	Answer as many as you possibly can.\n" +
		"    The more correct, the higher your score!");		
		instructionsLayout.getChildren().add(instructionsText);
		instructionsLayout.setAlignment(Pos.CENTER);
		Scene instructionsScene = new Scene(instructionsLayout, 400, 300);
		instructionsLayout.getChildren().add(backButton);

		instructions.setOnAction(e -> primaryStage.setScene(instructionsScene));
		backButton.setOnAction(e -> primaryStage.setScene(scene));
		
		//this closes the program
		exit.setOnAction(e -> primaryStage.close());
		
		//this restarts the game if executed
		restart.setOnAction(e -> {
			questionCount = 0;
			score = 0;
			answerBox.setDisable(false);
			submit.setDisable(false);
			answerBox.clear();
			feedback.setText("");
			generateQuestion();
			countdown.stop();
			timer = 60;
			timerLabel.setText("Time: : " + timer);
			countdown.play();
			primaryStage.setScene(difficultyScene);
		});
	}
	
	private void generateQuestion() {
		Random random = new Random();
		
		//two numbers help randomly generate the question
		int num1 = random.nextInt(maxNumber) + 1;
		int num2 = random.nextInt(maxNumber) + 1;
		int operations = random.nextInt(4);
		
		String operator = "";
		
		//the operations are displayed based on the integer
		switch (operations) {
		
		case 0:
			correctAnswer = num1 + num2;
			operator = "+";
			break;
			
		case 1:
			correctAnswer = num1 - num2;
			operator = "-";
			break;
			
		case 2:
			correctAnswer = num1 * num2;
			operator = "*";
			break;
			
		case 3:
		//checks when the 2 integers are evenly divisible
			while(num1 % num2 != 0) {
				num1 = random.nextInt(maxNumber) + 1;
				num2 = random.nextInt(maxNumber) + 1;
			}
			correctAnswer = num1 / num2;
			operator = "/";
			break;
		}
		
		//displays the question on the screen
		questionLabel.setText(num1 + " " + operator + " " + num2);

	}

}