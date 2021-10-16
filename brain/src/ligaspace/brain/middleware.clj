(ns ligaspace.brain.middleware
  (:require
   [ring.middleware.cors :refer [wrap-cors]]
   [ring.middleware.jwt :as jwt]
   [reitit.ring.middleware.exception :as exception]
   [taoensso.timbre :as timbre :refer [error]]))


(def wrap-dev-cors #(wrap-cors %
                               :access-control-allow-origin [#".*"]
                               :access-control-allow-methods [:get :post]))


(def wrap-jwt #(jwt/wrap-jwt %
                             {:reject-missing-token? true
                              :issuers               {"http://127.0.0.1:8080/auth/realms/LIGASPACE"
                                                      {:alg          :RS256
                                                       :jwk-endpoint "http://127.0.0.1:8080/auth/realms/LIGASPACE/protocol/openid-connect/certs"}}}))


;; type hierarchy
(derive ::error ::exception)
(derive ::failure ::exception)
(derive ::horror ::exception)




(defn handler [default-message ex _]
  (let [exception-data (:ls-exception (ex-data ex))]
    {:status (or (:status exception-data) 500)
     :body   {:message    (or (:message exception-data) default-message)
              :validation (or (:validation exception-data) [])}}))



(def exception-middleware
  (let [default-msg "We have a problem and we are fixing it"
         ]
    (exception/create-exception-middleware
    (merge
     exception/default-handlers
     {
    ;;   :reitit.coercion/request-coercion (partial {} "Bad request!")

    ;;   :reitit.coercion/response-coercion (partial handler "Bad request!")

      :error (partial handler default-msg)

      ::exception (partial handler default-msg)

      java.sql.SQLException (partial handler default-msg)

      ::exception/default (partial handler default-msg)

      ::exception/wrap (fn [handler e request]
                         (error "ERROR" (pr-str (:uri request)) (ex-message e))
                         (handler e request))}))))



