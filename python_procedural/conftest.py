import sys
import os

# Добавляем корень проекта в sys.path для корректных импортов в тестах
sys.path.insert(0, os.path.abspath(os.path.dirname(__file__)))