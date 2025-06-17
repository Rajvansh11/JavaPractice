package ExceptionHandling;
/*
Exception Hierarchy in Java:

             Throwable
                |
       ---------------------
       |                   |
     Error             Exception
                          |
             -------------------------
             |                       |
    Checked Exceptions     Runtime (Unchecked) Exceptions
             |                       |
     ----------------         --------------------------
     |              |         |                        |
 IOException   SQLException  NullPointerException   ArrayIndexOutOfBoundsException
 etc.              etc.      ArithmeticException     ClassCastException
                             etc.                    etc.

Explanation:
- All exceptions in Java inherit from the Throwable class, which is the superclass of all errors and exceptions.

- Error:
  Serious issues that a program should not attempt to handle.
  These are generally caused by the JVM or system-level problems (e.g., OutOfMemoryError, StackOverflowError).
  They indicate conditions that are not meant to be caught or handled by application code.

- Checked Exceptions:
  These are exceptions that the compiler forces you to handle.
  You must either:
    1. Catch them using a try-catch block, or
    2. Declare them using the 'throws' clause in your method signature.
  Checked exceptions are typically encountered when calling methods that interact with external systems,
  such as file I/O, network access, or database operations.
  For example, if a method you're calling throws IOException, your code must explicitly handle or declare it.

- Runtime (Unchecked) Exceptions:
  These are not checked by the compiler at compile-time.
  They usually occur due to programming mistakes, such as invalid logic or missing validations.
  Common causes include:
    - Accessing an object that is null (NullPointerException)
    - Dividing by zero (ArithmeticException)
    - Invalid casting (ClassCastException)
    - Accessing an array with an illegal index (ArrayIndexOutOfBoundsException)
  These exceptions arise during runtime and indicate bugs in the code that should be fixed by the developer.

Summary:
- Checked exceptions: Must be handled or declared — enforced by the compiler.
- Runtime exceptions: Caused by coding errors — not enforced by the compiler but must be avoided through proper coding practices.
- Remember that when a class extends Throwable or Exception ,it becomes a Checked Exception and must be handled at compile time by using try-catch or throws
- If a class extends Error or RuntimeException,it becomes a Runtime Exception
- It's usually not recommended to extend Throwable
- We cannot call the initCause() on an Exception twice otherwise we will get IllegalStateException!
*/

import Util.Candidates;

import java.util.Arrays;

class CandidateAgeException extends Exception//this is a checked exception and hence must be handled at compile time
{
    String message;
    Candidates candidateErrorObject;

    CandidateAgeException(String message, Candidates c) {
        super(message);
        candidateErrorObject = c;
    }

    CandidateAgeException(String message, Throwable cause, Candidates c) {
        super(message, cause);
        candidateErrorObject = c;
    }

    CandidateAgeException(Throwable cause, Candidates c) {
        super(cause);
        candidateErrorObject = c;
    }
}

class CandidateFirstNameNullException extends RuntimeException {
    String message;
    Candidates candidateErrorObject;

    CandidateFirstNameNullException(String msg, Candidates c) {
        super(msg);
        candidateErrorObject = c;
    }

    CandidateFirstNameNullException(String msg, Throwable cause, Candidates c) {
        super(msg, cause);
        candidateErrorObject = c;
    }

    CandidateFirstNameNullException(Throwable cause, Candidates c) {
        super(cause);
        candidateErrorObject = c;
    }
}

class InvalidCandidateException extends Throwable {
    String message;
    Candidates candidateErrorObject;

    InvalidCandidateException(String msg, Candidates c) {
        super(msg);
        candidateErrorObject = c;
    }

    InvalidCandidateException(String msg, Throwable cause, Candidates c) {
        super(msg, cause);
        candidateErrorObject = c;
    }

    InvalidCandidateException(Throwable cause, Candidates c) {
        super(cause);
        candidateErrorObject = c;
    }

}

public class CustomExceptionHandling extends Exception {
    public static void main(String[] args) {
        Candidates[] candidates = getCandidatesArray();
        System.out.println("...filtering valid age candidates");
        try {
            filterValidAgeCandidates(candidates);
        } catch (InvalidCandidateException invalidCandidateException) {
            Throwable ex = invalidCandidateException;
            while (ex != null) {
                System.out.println(ex.getMessage());
                ex = ex.getCause();
            }
        }
        System.out.println("...filtering valid name candidates");
        try {
            filterValidNameCandidates(candidates);
        } catch (InvalidCandidateException invalidCandidateException) {
            Throwable ex = invalidCandidateException;
            while (ex != null) {
                System.out.println(ex.getMessage());
                ex = ex.getCause();
            }
        }

    }

    public static Candidates[] getCandidatesArray() {
        Candidates c1 = new Candidates("", "rajvansh", 23, "swimming");
        Candidates c2 = new Candidates("akshay", "kumar", 21, "hockey");
        Candidates c3 = new Candidates("prateek", "kumar", 15, "badminton");
        Candidates c4 = new Candidates("surendrakumar", "yadav", 24, "cricket");
        Candidates c5 = new Candidates("ansh", "kumar", 22, "kabaddi");

        return new Candidates[]{c1, c2, c3, c4, c5};
    }

    public static void filterValidAgeCandidates(Candidates[] candidatesArr) throws InvalidCandidateException {
        Candidates invalidCandidate = null;
        try {
            for (Candidates c : candidatesArr) {
                if (c.getAge() < 20) {
                    invalidCandidate = c;
                    throw new CandidateAgeException("the candidates is less than 20 years old !", c);
                }
            }
        } catch (CandidateAgeException cae) {
            throw new InvalidCandidateException("this is an invalid candidate", cae, invalidCandidate);
            /*
            in the above line we are setting the cause via the constructor call.If we did not do that
            we would have to do as below:

            catch(CandidateAgeException cae)
            {
                InvalidCandidateException ice=new InvalidCandidateException("this is an invalid candidate",invalidCandidate);
                ice.initCause(cae);
                throw ice;
            }
             */
        }
    }

    public static void filterValidNameCandidates(Candidates[] candidatesArr) throws InvalidCandidateException {
        Candidates invalidCandidate = null;
        try {
            for (Candidates c : candidatesArr) {
                if (c.getFirstName().isEmpty()) {
                    invalidCandidate = c;
                    throw new CandidateFirstNameNullException("the candidate's first name isn't valid !", c);
                }
            }
        } catch (CandidateFirstNameNullException cfne) {
            throw new InvalidCandidateException("this is an invalid candidate", cfne, invalidCandidate);
        }
    }
}