package com.allatori.analysis.cli;
public abstract class VerifierBootstrap {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Verifier front-end: need exactly one argument.");
            System.exit(1);
        }
        int lastIndexOf = args[0].lastIndexOf(".class");
        if (lastIndexOf != -1) {
            args[0] = args[0].substring(0, lastIndexOf);
        }
        args[0] = args[0].replace('/', '.');
        try {
            Class.forName(args[0]);
            System.out.println("NativeVerifier: Class file '" + args[0] + "' seems to be okay.");
            System.exit(0);
        } catch (ClassNotFoundException classNotFoundException) {
            System.out.println("NativeVerifier: FILE NOT FOUND: '" + args[0] + "'.");
            System.exit(1);
        } catch (ExceptionInInitializerError exceptionInInitializerError) {
            System.out.println("NativeVerifier: ExceptionInInitializerError encountered on '" + args[0] + "'.");
            System.out.println(exceptionInInitializerError);
            System.exit(1);
        } catch (LinkageError linkageError) {
            System.out.println("NativeVerifier: LinkageError encountered on '" + args[0] + "'.");
            System.out.println(linkageError);
            System.exit(1);
        } catch (Throwable th) {
            System.out.println("NativeVerifier: Unspecified verification error on'" + args[0] + "'.");
            System.exit(1);
        }
    }
}
