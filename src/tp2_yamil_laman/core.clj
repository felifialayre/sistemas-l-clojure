(ns tp2-yamil-laman.core
  (:require [tp2-yamil-laman.sistemaL :as sistemaL]
            [tp2-yamil-laman.tortuga :as tortuga]
            [tp2-yamil-laman.svg :as svg])
  (:gen-class))

(defn -main [& args]
  (let [[archivo-sl iteraciones archivo-svg] args
        sistema (sistemaL/leer-sistema-l archivo-sl)
        cadena (sistemaL/expandir sistema (Integer/parseInt iteraciones))
        lineas (tortuga/generar-lineas cadena (:angulo sistema))]
    (svg/generar-archivo-svg lineas archivo-svg)))