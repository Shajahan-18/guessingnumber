import random


def guessing_game():
    print("=== Number Guessing Game ===")
    print("I'm thinking of a number between 1 and 100.\n")

    secret = random.randint(1, 100)
    attempts = 0
    max_attempts = 10

    while attempts < max_attempts:
        guess_input = input(f"Attempt {attempts + 1}/{max_attempts} - Your guess: ")

        # Validate input
        try:
            guess = int(guess_input)
        except ValueError:
            print("Please enter a whole number.\n")
            continue

        if guess < 1 or guess > 100:
            print("Please guess a number between 1 and 100.\n")
            continue

        attempts += 1

        if guess < secret:
            print("Too low! Try higher.\n")
        elif guess > secret:
            print("Too high! Try lower.\n")
        else:
            print(f"Correct! You guessed it in {attempts} attempt(s). Well done!\n")
            return

    print(f"Out of attempts! The number was {secret}. Better luck next time!\n")


def play_again():
    while True:
        choice = input("Play again? (yes/no): ").strip().lower()
        if choice in ("yes", "y"):
            return True
        elif choice in ("no", "n"):
            return False
        else:
            print("Please type yes or no.")


if __name__ == "__main__":
    while True:
        guessing_game()
        if not play_again():
            print("Thanks for playing. Goodbye!")
            break
