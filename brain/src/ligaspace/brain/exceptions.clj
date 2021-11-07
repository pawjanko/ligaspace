(ns ligaspace.brain.exceptions)


(defn validation-exception
  ([log-msg]
   (ex-info log-msg {:ls-exception {:status  400}}))
  ([log-msg validations]
   (ex-info log-msg {:ls-exception {:status      400
                                    :validations validations}})))

(defn forbidden-exception
  ([log-msg]
   (ex-info log-msg {:ls-exception {:status  403}}))
  ([log-msg validations]
   (ex-info log-msg {:ls-exception {:status      403
                                    :validations validations}})))
