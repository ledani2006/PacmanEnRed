#!/bin/bash
cd ../
javac -cp "bin:Dependencias/*" -d bin $(find src -name "*.java")
java -cp "bin:Dependencias/*" Servidor.Servidor
