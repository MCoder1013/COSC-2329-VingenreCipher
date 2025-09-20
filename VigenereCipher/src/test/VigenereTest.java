package test;

import encryption.VigenereCipher_DeVaney;


public class VigenereTest {
	
	public static void main(String[] args) {
//		test_getMatrixEntry();
//		test_encrypt();
		test_encryptArray();
//		test_getColumn();
//		test_decrypt();
//		test_decryptArray();
	}
	private static void test_getMatrixEntry()
	{
		char row = 's';
		char column = 'm';
		char expectedRV = 'E';
		System.out.println("VC.getMatrixEntry(" +") = " +
							VigenereCipher_DeVaney.getMatrixEntry(row, column) + ": " +
							"should equal " + expectedRV);
		
	}
	
	private static void test_encrypt()
	{
		String row = "matthew";
		String column = "front";
		char expectedRV = 'E';
		System.out.println("VC.encrypt(" +") = " +
							VigenereCipher_DeVaney.encrypt(row, column) + ": " +
							"should equal " + expectedRV);
		
	}
	
	private static void test_encryptArray()
	{
		String[] row = {"im", "matthew", "i", "like", "pretzels"};
		String column = "devaney";
		char expectedRV = 'E';
		System.out.println("VC.encrypt(" +") = " +
							VigenereCipher_DeVaney.encrypt(row, column) + ": " +
							"should equal " + expectedRV);
		
	}
	
	private static void test_getColumn()
	{
		char row = 'f';
		char column = 'R';
		char expectedRV = 'm';
		System.out.println("VC.getMatrixEntry(" +") = " +
							VigenereCipher_DeVaney.getColumn(row, column) + ": " +
							"should equal " + expectedRV);
		
	}
	
	
	private static void test_decrypt()
	{
		String row = "RRHGAJN";
		String column = "front";
		String expectedRV = "matthew";
		System.out.println("VC.decrypt(" +") = " +
							VigenereCipher_DeVaney.decrypt(row, column) + ": " +
							"should equal " + expectedRV);
		
	}
	
	private static void test_decryptArray()
	{
		String[] row = {"CSASTP","KV","SIQUT","GQU","CSASTPIUAQJB"};
		String column = "abcd";
		String expectedRV = "crypto is short for cryptography";
		System.out.println("VC.encrypt(" +") = " +
							VigenereCipher_DeVaney.decrypt(row, column) + ": " +
							"should equal " + expectedRV);
		
	}
}
