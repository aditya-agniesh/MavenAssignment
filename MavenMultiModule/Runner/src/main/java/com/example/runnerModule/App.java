package com.example.runnerModule;

import com.example.module1.Module1Service;
import com.example.module2.Module2Service;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Module1Service.run();
        Module2Service.run();
    }
}
