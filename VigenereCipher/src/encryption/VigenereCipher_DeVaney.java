package encryption;

import java.util.Arrays;
import java.util.List;

public interface VigenereCipher_DeVaney
{
	
	
	public final static List<Character> ENGLISH_LOWERCASE_LETTERS_LIST = Arrays.asList('a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 
            'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z');
	public final static List<Character> ENGLISH_UPPERCASE_LETTERS_LIST = Arrays.asList('A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 
            'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z');
	
	public final static int lengthOfAlphabet = ENGLISH_LOWERCASE_LETTERS_LIST.size();
	
	
	private static int totalCharsInMessage(String[] plainMessage) // helper method that counts total chars in String[]
	{
		int charCount = 0; 
		
		for(int i = 0; i < plainMessage.length; i++) 
		{
			String wordBeingCounted = plainMessage[i];
			for(int j = 0; j < wordBeingCounted.length(); j++)
			{
				charCount++; 
			}
		}
		return charCount; 
		
	}
	
	public static String encrypt(String[] plainMessage, String key)
	{
		String RV = ""; 
		String stringBeingEncrypted = ""; 
		
		int amountToUseKey = (totalCharsInMessage(plainMessage) / key.length()); // takes value from totalChars and divides it to see how many tiems the key fits
		
		key = key.repeat(amountToUseKey + 1); // multiplies key my amount to use + 1 incase it is zero
		
		for(int i = 0; i < plainMessage.length; i++) // for loop that runs for length of plain message
		{
			
			stringBeingEncrypted = plainMessage[i]; // pulls out each word 
			
			String encryptedString = encrypt(stringBeingEncrypted, key);
			
			RV += encryptedString + " "; // adds the string encrypted + a space to be ready for next value
	
			key = key.substring(stringBeingEncrypted.length()); // updates the key by slicing off the values used
		}
		
		return RV.trim(); // trims out end space
	}
	
	public static String encrypt(String plainText, String key)
	{
		String RV = ""; 
		for(int i = 0; i < plainText.length(); i++) // for loop that goes for length of plain text
		{
			char valueBeingEncrypted = plainText.charAt(i);
			char keyValueUsed = key.charAt(i);
			
			char encryptedValue = getMatrixEntry(valueBeingEncrypted, keyValueUsed); // gets the encrypted value using getMatrixEntry
			
			RV = RV + encryptedValue; // adds value to RV value
			key += keyValueUsed; // updates the key
		}
		
		return RV; 
		
		
	}
	
	public static String decrypt(String[] encryptedMessage, String key)
	{
		String RV = ""; 
		String stringBeingDecrypted = ""; 
		
		int amountToUseKey = (totalCharsInMessage(encryptedMessage) / key.length()); // gets value from total chars and divides by key length
		
		key = key.repeat(amountToUseKey+1); 
		
		for(int i = 0; i < encryptedMessage.length; i++) // loops over encrypted message
		{
			
			stringBeingDecrypted = encryptedMessage[i]; // pulls each word out.
			
			String encryptedString = decrypt(stringBeingDecrypted, key);
			
			RV += encryptedString + " "; 
	
			key = key.substring(stringBeingDecrypted.length()); // updates key length
		}
		
		
		
		return RV.trim(); // trims out end space
	}
	
	public static String decrypt(String encryptedText, String key)
	{
		String RV = ""; 
		for(int i = 0; i < encryptedText.length(); i++) // loops over each value in encrypted text and decrypts it
		{
			char valueBeingDecrypted = encryptedText.charAt(i);
			char keyValueUsed = key.charAt(i);
			
			char decryptedValue = getColumn(keyValueUsed, valueBeingDecrypted); 
			
			RV = RV + decryptedValue;
			key += keyValueUsed;
		}
		
		return RV; 
	}
	
	public static char getMatrixEntry(char row, char column)
	{
		char RV = 0; 
		

		int indexOfRow = ENGLISH_LOWERCASE_LETTERS_LIST.indexOf(row); // gets index of row and column
		int indexOfCol = ENGLISH_LOWERCASE_LETTERS_LIST.indexOf(column);
		
		int targetCanidateIndex = 0;
		boolean lessThanAlphabetLength = (targetCanidateIndex < lengthOfAlphabet); 
		
		
		int indexOfReturnValue = (indexOfRow + indexOfCol);
		
		lessThanAlphabetLength = (indexOfReturnValue < lengthOfAlphabet);
	
		if(!(lessThanAlphabetLength)) // if return index is greater than 26 it subtracts 26
		{
			indexOfReturnValue -= lengthOfAlphabet;
		}
		
		RV = ENGLISH_UPPERCASE_LETTERS_LIST.get(indexOfReturnValue); 
		
		return RV;
	}
	
	public static char getColumn(char row, char matrixEntry)
	{
		char RV = 0; 
		
		int indexOfRow = ENGLISH_LOWERCASE_LETTERS_LIST.indexOf(row); // index fo row and matrix entry 
		int indexOfMatrixEntry = ENGLISH_UPPERCASE_LETTERS_LIST.indexOf(matrixEntry);
		
		int indexOfCol = indexOfMatrixEntry - indexOfRow;
		if(indexOfCol < 0) // if the index of the col is less that zero it will add 26 to get final index
		{
			indexOfCol += lengthOfAlphabet;
		}
		
		RV = ENGLISH_LOWERCASE_LETTERS_LIST.get(indexOfCol);
		
		return RV;
	}
}