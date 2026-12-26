package com.example.AI_Agents_Proj.aitools;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CalculatorTool {

    @Tool(description = """
            This tool performs basic arithmetic operations such as addition, subtraction, multiplication, and division.
            It takes three parameters: the operation to perform (add, subtract, multiply, divide) and two numbers (a and b).
            The tool returns the result of the specified operation on the two numbers.
            """)

    public double calculate(
            @ToolParam(description = "Operation : add, subtract, multiply, divide, modulus, power")
            String operation,
            @ToolParam(description = "First number")
            double a,
            @ToolParam(description = "Second number")
            double b){

        log.info("CalculatorTool called with operation: {}, a: {}, b: {}", operation, a, b);
        switch (operation) {
            case "add": return a+b;
            case "subtract": return a-b;
            case "multiply": return a*b;
            case "divide": return a/b;
            case "modulus": return a%b;
            case "power": return Math.pow(a,b);
        }
        throw new IllegalArgumentException("Invalid operator");
    }


}
