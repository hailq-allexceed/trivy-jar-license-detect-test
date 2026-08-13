package com.ecommerce.core;

import java.io.ByteArrayOutputStream;
import java.util.List;

import net.sourceforge.plantuml.SourceStringReader;

public class EcommerceCoreMain {
    public static void main(String[] args) {

        System.out.println(
            "[CORE] Ecommerce Core started"
        );
        
        InfrastructureCheck.checkOracleDriver();

        ProductCatalog catalog =
            new ProductCatalog();

        List<Product> products =
            catalog.loadSampleProducts();

        System.out.println(
            "[CORE] Loaded products: "
            + products.size()
        );

        for (Product product : products) {
            System.out.println(
                "[CORE] " + product
            );
            
            try {

                OrderReportGenerator generator =
                        new OrderReportGenerator();

                byte[] pdf =
                        generator.generate(products);

                System.out.println(
                        "[CORE] Order PDF generated"
                );

                System.out.println(
                        "[CORE] PDF size: "
                        + pdf.length
                        + " bytes"
                );

            } catch (Exception e) {

                System.err.println(
                        "[CORE] Failed to generate order PDF"
                );

                e.printStackTrace();
            }
        }

        generateArchitectureDiagram();

        System.out.println(
            "[CORE] Ecommerce Core finished"
        );
    }

    private static void generateArchitectureDiagram() {

        String uml =
            "@startuml\n"
            + "EcommerceWeb --> EcommerceAuth\n"
            + "EcommerceWeb --> EcommerceCore\n"
            + "EcommerceCore --> ProductCatalog\n"
            + "EcommerceCore --> Product\n"
            + "@enduml";

        try {

            SourceStringReader reader =
                new SourceStringReader(uml);

            ByteArrayOutputStream output =
                new ByteArrayOutputStream();

            reader.generateImage(output);

            System.out.println(
                "[CORE] PlantUML diagram generated in memory: "
                + output.size()
                + " bytes"
            );

        } catch (Exception e) {

            System.err.println(
                "[CORE] PlantUML generation failed: "
                + e.getMessage()
            );
        }
    }
}