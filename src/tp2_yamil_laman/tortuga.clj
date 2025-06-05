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
  (loop [estado {:pos [0 0], :direccion 270}
         i 0
         lineas []
         stack []]
    (if (>= i (count fractal))
      lineas
      (let [actual (nth fractal i)]
        (cond
          (= actual \|) ;; girar 180
          (recur (update estado :direccion #(mod (+ % 180) 360)) (inc i) lineas stack)

          (= actual \+) ;; girar derecha
          (recur (update estado :direccion #(mod (+ % angulo) 360)) (inc i) lineas stack)

          (= actual \-) ;; girar izquierda
          (recur (update estado :direccion #(mod (- % angulo) 360)) (inc i) lineas stack)

          (= actual \[) ;; apilar estado
          (recur estado (inc i) lineas (conj stack estado))

          (= actual \]) ;; desapilar estado
             (if (empty? stack)
               (recur estado (inc i) lineas stack)
               (let [nuevo-estado (peek stack)
                     nuevo-stack (pop stack)]
                    (recur nuevo-estado
                           (inc i)
                           lineas
                           nuevo-stack)))
          (or (= actual \F) (= actual \G)) ;; avanzar y dibujar
          (let [inicio (:pos estado)
                fin (avanzar inicio (:direccion estado))]
            (recur (assoc estado :pos fin)
                   (inc i)
                   (conj lineas [inicio fin])
                   stack))
          (or (= actual \f) (= actual \g)) ;; avanzar sin dibujar
          (let [fin (avanzar (:pos estado) (:direccion estado))]
            (recur (assoc estado :pos fin) (inc i) lineas stack))

          :else
          (recur estado (inc i) lineas stack))))))