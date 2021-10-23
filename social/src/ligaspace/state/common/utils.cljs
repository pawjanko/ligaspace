(ns ligaspace.state.common.utils
  (:require
   [ajax.json :as json]
   [ligaspace.config :refer [brain-url]]))

(defn- auth-header
  [db]
  {:Authorization (str "Bearer " (-> db
                                     (:user-info)
                                     (:token)))})


(defn xhr-default
  [db {:keys [method suffix-uri on-success on-failure params]}]
  {:method          method
   :uri (str brain-url suffix-uri)
   :headers         (auth-header db)
   :format          (json/json-request-format {:keywords? true})
   :response-format (json/json-response-format {:keywords? true})
   :params params
   :on-success      on-success
   :on-failure      on-failure
   :timeout         10000})