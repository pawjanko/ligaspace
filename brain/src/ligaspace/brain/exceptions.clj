(ns ligaspace.brain.exceptions)


(defn validation-exception
  ([log-msg]
   (ex-info log-msg {:ls-exception {:message "Bad request!"
                                    :status  400}}))
  ([log-msg validation]
   (ex-info log-msg {:ls-exception {:message    "Bad request!"
                                    :status     400
                                    :validation validation}})))

(defn forbidden-exception
  ([log-msg]
   (ex-info log-msg {:ls-exception {:message "Forbidden!"
                                    :status  403}}))
  ([log-msg validation]
   (ex-info log-msg {:ls-exception {:message    "Forbidden!"
                                    :status     403
                                    :validation validation}})))
