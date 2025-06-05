(ns tp2-yamil-laman.svg
    (:require [clojure.string :as str]))

(defn svg-de-linea [[p1 p2]]
      (let [[x1 y1] p1
            [x2 y2] p2]
           (format "<line x1=\"%d\" y1=\"%d\" x2=\"%d\" y2=\"%d\" stroke=\"black\" stroke-width=\"1\"/>"
                   (Math/round (double x1))
                   (Math/round (double y1))
                   (Math/round (double x2))
                   (Math/round (double y2)))))

(defn limites-coordenadas [segmentos]
      (let [coor-x (mapcat (fn [[[x1 _] [x2 _]]] [x1 x2]) segmentos)
            coor-y (mapcat (fn [[[ _ y1] [_ y2]]] [y1 y2]) segmentos)]
           {:x-min (apply min coor-x)
            :x-max (apply max coor-x)
            :y-min (apply min coor-y)
            :y-max (apply max coor-y)}))

(defn generar-archivo-svg [lineas archivo]
      (let [{:keys [x-min x-max y-min y-max]} (limites-coordenadas lineas)
            margen 50
            origen-x (- x-min margen)
            origen-y (- y-min margen)
            ancho-total (+ (- x-max x-min) (* 2 margen))
            alto-total (+ (- y-max y-min) (* 2 margen))
            encabezado (format "<svg viewBox=\"%d %d %d %d\" xmlns=\"http://www.w3.org/2000/svg\">\n"
                               (int origen-x) (int origen-y) (int ancho-total) (int alto-total))
            cuerpo (apply str (map #(str "  " (svg-de-linea %) "\n") lineas))
            cierre "</svg>\n"]
           (spit archivo (str encabezado cuerpo cierre))))
