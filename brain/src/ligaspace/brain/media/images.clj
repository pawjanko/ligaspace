(ns ligaspace.brain.media.images
  (:require
   [taoensso.timbre :as timbre :refer [info]]
   [ligaspace.brain.s3.images :as s3-images]))


(defn upload-profile-picture
  [_request]
  (let [file (get-in _request [:multipart-params "file" :tempfile])] ; TODO validation
    (s3-images/upload-profile-picture file)
    {:status 200}))





