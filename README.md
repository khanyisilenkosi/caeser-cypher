Cypher (Caesar Cipher in Java)

This project is a simple Java implementation of the Caesar Cipher, one of the oldest and most famous encryption techniques.
It allows you to encrypt and decrypt text using a shift key.

How It Works

Each letter is shifted forward or backward in the alphabet by a chosen number (the shift key).

Letters wrap around the alphabet if they go past Z or z.

Non-alphabetic characters (spaces, punctuation, numbers) are not changed.

For example, with a shift of 3:

A → D

B → E

C → F

Z → C

So "HELLO" with a shift of 3 becomes "KHOOR".
Decrypting "KHOOR" with the same shift key returns it back to "HELLO".

Features

Encrypt text with a shift key.

Decrypt previously encrypted text with the same shift key.

Supports both uppercase and lowercase letters.

Preserves spaces, punctuation, and numbers.
