(ns tp2-yamil-laman.sistemaL)

(defn leer-sistema-l [archivo]
  (let [lineas (clojure.string/split-lines (slurp archivo))
        angulo (Double/parseDouble (first lineas))
        axioma (second lineas)
        reglas (into {} (map #(let [[p s] (clojure.string/split % #" ")] [p s]) (drop 2 lineas)))]
    {:angulo angulo :axioma axioma :reglas reglas}))

;funcion de lectura de archivo, deja un diccionario de claves 'angulo', 'axioma' y 'reglas'.

(defn expandir [sistema iter]
  (let [reglas (:reglas sistema)]
    (loop [cadena (:axioma sistema) i 0]
      (if (= i iter)
        cadena
        (recur (apply str (map #(get reglas (str %) (str %)) cadena)) (inc i))))))
;funcion de iterado recursivo para expandir la cantidad pasada por parámetro el axioma