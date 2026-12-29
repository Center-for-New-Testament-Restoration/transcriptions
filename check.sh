#!/bin/bash

# Relaunch in terminal if not running in one
if [ -z "$TERM" ] || [ ! -t 0 ]; then
    gnome-terminal -- bash -c "\"$0\"
    read -p 'Press Enter to exit...'"
    exit
fi

java -cp ./antlr:./antlr/rules:./antlr/antlr.jar org.antlr.v4.gui.TestRig MES start ./manuscripts/*.txt
java -cp ./antlr:./antlr/rules:./antlr/antlr.jar org.antlr.v4.gui.TestRig MES start ./quotations/*.txt
