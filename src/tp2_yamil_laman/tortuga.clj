(ns tp2-yamil-laman.tortuga)

(defn a-radianes [angulo]
  (* angulo Math/PI (/ 1 180)))

(defn avanzar [pos-inicial angulo]
  (let [radianes (a-radianes angulo)
        [x y] pos-inicial
        dx (* 10 (Math/cos radianes))
        dy (* 10 (Math/sin radianes))]
    [(+ x dx) (+ y dy)]))

(defn generar-lineas [fractal angulo]
  (loop [estado {:pos [0 0], :stack [], :direccion 0}
         i 0
         lineas []]
    (if (>= i (count fractal))
      lineas
      (let [actual (nth fractal i)]
        (cond
          (= actual \|) ;; girar 180
          (recur (update estado :direccion #(mod (+ % 180) 360)) (inc i) lineas)

          (= actual \+) ;; girar derecha
          (recur (update estado :direccion #(mod (+ % angulo) 360)) (inc i) lineas)

          (= actual \-) ;; girar izquierda
          (recur (update estado :direccion #(mod (- % angulo) 360)) (inc i) lineas)

          (= actual \[) ;; apilar estado
          (recur (update estado :stack conj (select-keys estado [:pos :direccion])) (inc i) lineas)

          (= actual \]) ;; desapilar estado
          (let [[pos dir] (peek (:stack estado))
                nuevo-stack (pop (:stack estado))]
            (recur (assoc estado :pos pos :direccion dir :stack nuevo-stack)
                   (inc i) lineas))

          (or (= actual \F) (= actual \G)) ;; avanzar y dibujar
          (let [inicio (:pos estado)
                fin (avanzar inicio (:direccion estado))]
            (recur (assoc estado :pos fin)
                   (inc i)
                   (conj lineas [inicio fin])))
          (or (= actual \f) (= actual \g)) ;; avanzar sin dibujar
          (let [fin (avanzar (:pos estado) (:direccion estado))]
            (recur (assoc estado :pos fin) (inc i) lineas))

          :else
          (recur estado (inc i) lineas))))))