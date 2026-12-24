# Password Strength Checker

A simple Java console program that rates how strong a password is.

## How it scores

Each requirement adds points to a total score (maximum 12):

| Requirement | Points |
|-------------|--------|
| Length of 14+ characters | 4 |
| Symbol (`! @ # $ % & * ? -`) | 3 |
| Uppercase letter (A-Z) | 2 |
| Number (0-9) | 2 |
| Lowercase letter (a-z) | 1 |

## Strength ratings

| Score | Rating |
|-------|--------|
| 0-2 | Very Weak |
| 3-4 | Weak |
| 5-6 | Good |
| 7-8 | Great |
| 9-10 | Strong |
| 11-12 | Very Strong |

## Example

```
[Password Checker]

Input Password: Abc123!xyz9876
Password Strength: Very Strong
```

## Language

- Java
