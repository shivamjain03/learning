package com.example.learning_shivam.design_patterns.structure.adapter;

public class AdapterExample {

    /*
    just like real rife adaptor which provides compatibilty with the device.

    The Adapter design pattern lets you convert the interface of a class into another interface that a client expects.
     It acts as a bridge between two incompatible interfaces, allowing them to work together.

     The Problem
     Imagine you have an existing application that processes data from a JsonDataProcessor which expects to receive data in JSON format. A new requirement comes in to also process data from an older, legacy system that only provides data in XML format via an XmlDataProcessor. You don't want to rewrite your core application logic or the legacy XML processor.

    The Solution: An XML-to-JSON Adapter
    The Adapter pattern solves this by creating a new class, the XmlToJsonAdapter, that acts as a translator. It takes the XML data from the legacy system and converts it into the JSON format that your application's JsonDataProcessor understands.

     */
}
