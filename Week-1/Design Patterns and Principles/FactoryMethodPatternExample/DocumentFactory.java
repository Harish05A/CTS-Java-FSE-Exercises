package FactoryMethodPatternExample;

public abstract class DocumentFactory {
    // Factory method
    public abstract Document createDocument();

    // An operation that utilizes the product created by the factory method
    public void processDocument() {
        Document doc = createDocument();
        doc.open();
        doc.save();
        doc.close();
    }
}
