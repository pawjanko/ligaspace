(ns ligaspace.components.messages)


(defn error-message
  [header message]
  [:div.ui.negative.message
   [:div.header header]
   [:p message]])