(ns ligaspace.platform.common.reframe.misc
  (:require [re-frame.core :as re-frame]
            [ajax.json :as json]
            [ligaspace.platform.config :refer [brain-url]]))

(re-frame/reg-fx
 :misc/dispatch-events
 (fn [[events-to-dispatch]]
   (doall (map #(re-frame/dispatch %) events-to-dispatch))))

(defn- auth-header
  [db]
  {:Authorization (str "Bearer " (get-in db [:user-info :token]))})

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