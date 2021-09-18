(ns ligaspace.brain.s3.images
  (:require
   [amazonica.aws.s3 :as s3]))

(def credentials {:access-key    "00345e7107c2e4b0000000002"
                  :secret-key    "K003GeprbQ0GEuzLJSx5ys8hMKNaW9o"
                  :endpoint      "https://s3.eu-central-003.backblazeb2.com"})


(def s3-images-bucket "ligaspace-test")


(s3/list-objects credentials {:bucket-name s3-images-bucket})


(defn upload-profile-picture
  [file]
  (s3/put-object credentials 
                 s3-images-bucket
              (str (.toString (java.util.UUID/randomUUID)) ".jpg")
              file))


;; (def foo (java.io.File. "/tmp/foo.jpg"))

;; (s3/put-object credentials
               s3-images-bucket
               (str (.toString (java.util.UUID/randomUUID)) ".jpg")
               foo)


