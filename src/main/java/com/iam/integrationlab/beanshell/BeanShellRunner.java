package com.iam.integrationlab.beanshell;

import bsh.Interpreter;

public class BeanShellRunner {

    public static void main(String[] args) throws Exception {
        /*
         * this is for lesson1
         * Interpreter interpreter= new Interpreter();
         * interpreter.source("src/main/beanshell/lesson2-identity-attributes.bsh");
         */

        /* This is for lesson two */
        Interpreter interpreter = new Interpreter();
        // Make MockIdentity available to BeanShell
        interpreter.setClassLoader(
                BeanShellRunner.class.getClassLoader());

        // Import our Java class
        interpreter.eval(
                "import com.iam.integrationlab.beanshell.MockIdentity;");

        // Execute Lesson 2
        interpreter.source(
                "src/main/beanshell/lesson2-identity-attributes.bsh");

    }
}
