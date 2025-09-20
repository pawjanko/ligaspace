(ns ligaspace.platform.panel.table.logic
  (:require [ligaspace.platform.common.reframe.misc :refer [xhr-default]]
            [re-frame.core :as rf]))

(rf/reg-event-fx
 :table/show-table
 (fn [{:keys [db]} [_ _]]
   {:http-xhrio (xhr-default db {:method          :get
                                 :suffix-uri   "teams"
                                 :on-success      [::fetch-teams-success]
                                 :on-failure      [::fetch-teams-failure]})
    :db (-> db
            (assoc-in [:entities :teams] [])
            (assoc-in [:failure :fetch-teams] false)
            (assoc-in [:loading :fetch-teams] true))}))
