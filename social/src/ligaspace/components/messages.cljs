(ns ligaspace.components.messages)


(defn error-message
  [header message]
  [:div.ui.negative.message
   [:div.header header]
   [:p message]])


(defn warning-message
  [header message]
  [:div.ui.warning.message
   [:div.header header]
   [:p message]])