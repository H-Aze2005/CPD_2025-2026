// javac MatrixMultiplication.java
// java MatrixMultiplication

import java.util.Scanner;

public class MatrixMultiplication {

    // 1. Standard Multiplication (i-j-k)
    public static void onMult(int m_ar, int m_br) {
        long startTime, endTime;
        double temp;

        // Using 1D arrays to mimic C++ contiguous memory allocation
        double[] pha = new double[m_ar * m_ar];
        double[] phb = new double[m_ar * m_ar];
        double[] phc = new double[m_ar * m_ar];

        // Initialization
        for (int i = 0; i < m_ar; i++)
            for (int j = 0; j < m_ar; j++)
                pha[i * m_ar + j] = 1.0;

        for (int i = 0; i < m_br; i++)
            for (int j = 0; j < m_br; j++)
                phb[i * m_br + j] = (double) (i + 1);

        for (int i = 0; i < m_ar; i++)
            for (int j = 0; j < m_br; j++)
                phc[i * m_ar + j] = 0.0;

        startTime = System.currentTimeMillis();

        for (int i = 0; i < m_ar; i++) {
            for (int j = 0; j < m_br; j++) {
                temp = 0;
                for (int k = 0; k < m_ar; k++) {
                    temp += pha[i * m_ar + k] * phb[k * m_br + j];
                }
                phc[i * m_ar + j] = temp;
            }
        }

        endTime = System.currentTimeMillis();
        System.out.printf("Time: %3.3f seconds\n", (endTime - startTime) / 1000.0);

        System.out.println("Result matrix: ");
        for (int i = 0; i < 1; i++) {
            for (int j = 0; j < Math.min(10, m_br); j++) {
                System.out.print(phc[j] + " ");
            }
        }
        System.out.println();
    }

    // 2. Line Multiplication (i-k-j)
    public static void onMultLine(int m_ar, int m_br) {
        long startTime, endTime;

        double[] pha = new double[m_ar * m_ar];
        double[] phb = new double[m_ar * m_ar];
        double[] phc = new double[m_ar * m_ar];

        for (int i = 0; i < m_ar; i++)
            for (int j = 0; j < m_ar; j++)
                pha[i * m_ar + j] = 1.0;

        for (int i = 0; i < m_br; i++)
            for (int j = 0; j < m_br; j++)
                phb[i * m_br + j] = (double) (i + 1);

        for (int i = 0; i < m_ar; i++)
            for (int j = 0; j < m_br; j++)
                phc[i * m_ar + j] = 0.0; // Essential for correct accumulation

        startTime = System.currentTimeMillis();

        for (int i = 0; i < m_ar; i++) {
            for (int k = 0; k < m_ar; k++) {
                for (int j = 0; j < m_br; j++) {
                    phc[i * m_ar + j] += pha[i * m_ar + k] * phb[k * m_br + j];
                }
            }
        }

        endTime = System.currentTimeMillis();
        System.out.printf("Time: %3.3f seconds\n", (endTime - startTime) / 1000.0);

        System.out.println("Result matrix: ");
        for (int i = 0; i < 1; i++) {
            for (int j = 0; j < Math.min(10, m_br); j++) {
                System.out.print(phc[j] + " ");
            }
        }
        System.out.println();
    }

    // 3. Block Multiplication
    public static void onMultBlock(int m_ar, int m_br, int bkSize) {
        long startTime, endTime;

        double[] pha = new double[m_ar * m_ar];
        double[] phb = new double[m_ar * m_ar];
        double[] phc = new double[m_ar * m_ar];

        for (int i = 0; i < m_ar; i++)
            for (int j = 0; j < m_ar; j++)
                pha[i * m_ar + j] = 1.0;

        for (int i = 0; i < m_br; i++)
            for (int j = 0; j < m_br; j++)
                phb[i * m_br + j] = (double) (i + 1);

        for (int i = 0; i < m_ar; i++)
            for (int j = 0; j < m_br; j++)
                phc[i * m_ar + j] = 0.0;

        startTime = System.currentTimeMillis();

        for (int i0 = 0; i0 < m_ar; i0 += bkSize) {
            for (int k0 = 0; k0 < m_ar; k0 += bkSize) {
                for (int j0 = 0; j0 < m_br; j0 += bkSize) {
                    
                    for (int i = i0; i < Math.min(i0 + bkSize, m_ar); i++) {
                        for (int k = k0; k < Math.min(k0 + bkSize, m_ar); k++) {
                            for (int j = j0; j < Math.min(j0 + bkSize, m_br); j++) {
                                phc[i * m_ar + j] += pha[i * m_ar + k] * phb[k * m_br + j];
                            }
                        }
                    }
                    
                }
            }
        }

        endTime = System.currentTimeMillis();
        System.out.printf("Time: %3.3f seconds\n", (endTime - startTime) / 1000.0);

        System.out.println("Result matrix: ");
        for (int i = 0; i < 1; i++) {
            for (int j = 0; j < Math.min(10, m_br); j++) {
                System.out.print(phc[j] + " ");
            }
        }
        System.out.println();
    }

    // Interactive Menu mirroring the C++ behavior
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int op = 0;
        int lin, col, blockSize;

        do {
            System.out.println("\n1. Multiplication");
            System.out.println("2. Line Multiplication");
            System.out.println("3. Block Multiplication");
            System.out.println("0. Exit");
            System.out.print("Selection?: ");
            
            // Check to ensure valid integer input
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // clear the bad input
                continue;
            }
            op = scanner.nextInt();

            if (op == 0) break;

            System.out.print("Dimensions: lins=cols ? ");
            lin = scanner.nextInt();
            col = lin;

            switch (op) {
                case 1:
                    onMult(lin, col);
                    break;
                case 2:
                    onMultLine(lin, col);
                    break;
                case 3:
                    System.out.print("Block Size? ");
                    blockSize = scanner.nextInt();
                    onMultBlock(lin, col, blockSize);
                    break;
                default:
                    System.out.println("Invalid selection.");
            }

        } while (op != 0);
        
        scanner.close();
    }
}