#!/bin/bash
#
# # Relaunch in terminal if not running in one
if [ -z "$TERM" ] || [ ! -t 0 ]; then
    gnome-terminal -- bash -c "\"$0\"
    read -p 'Press Enter to exit...'"
    exit
fi

java -jar ./antlr.jar -o rules MES.g4
javac -cp antlr.jar ./rules/*.java
