(ns ligaspace.state.common.db)

(def default-db
  {:name "re-frame"
   :user-info nil
   :teams {:loading true
           :items? [{:name "Name"
                     :picture-url "http://localhost:5000/static/profile.webp"}]}})

