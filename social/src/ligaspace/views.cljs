(ns ligaspace.views
  (:require
   [re-frame.core :as re-frame]
   [ligaspace.events :as events]
   [ligaspace.routes :as routes]
   [ligaspace.subs :as subs]))

(defn home-panel []
  (let [name (re-frame/subscribe [::subs/name])]
    [:div
     [:h1
      (str "Hello from " @name ". This is the Home Page.eeeeeeeeeeXs")]

     [:div
      [:a {:on-click #(re-frame/dispatch [::events/navigate :leagues])}
       "go to About Page"]]]))

(defmethod routes/panels :home-panel [] [home-panel])


(defn top-bar
  []
  [:div
   (for [device-to-top-bar-id [["tablet.computer" "top-bar-tablet-computer"]
                               ["mobile" "top-bar-mobile"]]]
     [:div.ui.grid
      [(keyword (str "div#" (get device-to-top-bar-id 1) ".column." (get device-to-top-bar-id 0) ".only"))
       [:div.row
        [:div.ui.sticky
         [:div.ui.inverted.segment
          [:div.ui.inverted.secondary.menu
           [:div.item
            [:img.ui.small.image {:src "http://127.0.0.1:5000/static/LIGASPACE.svg"}]]
           [:div.right.menu
            [:a.item  [:i.user.friends.icon] (if (not (= "mobile" (get device-to-top-bar-id 0))) "ZESPOŁY")]
            [:a.active.item [:i.sitemap.icon] (if (not (= "mobile" (get device-to-top-bar-id 0))) "LIGI")]
            ;;  [:a.item {:on-click #(re-frame/dispatch [:ligaspace.security.events/logout-user])}]
            [:div.ui.right.dropdown.item ; TODO can be component
             [:img.ui.mini.rounded.image {:src "http://localhost:5000/static/profile.webp"}]
             [:i.dropdown.icon]
             [:div.menu
              [:div.item "Profil"]
              [:div.item "Ustawienia"]
              [:div.divider]
              [:div.item {:on-click #(re-frame/dispatch [:ligaspace.security.events/logout-user])} "Wyloguj"]]]]]]]]]])])


(defn leagues-panel []
  [:div
   [top-bar]
   [:div#context
    ;; [:div.ui.floating.labeled.icon.dropdown.button
    ;;  [:i.filter.icon]
    ;;  [:span.text "Filter"]
    ;;  [:div.menu
    ;;   [:div.header [:i.tags.icon] "\n      Filter by tag\n    "]
    ;;   [:div.divider]
    ;;   [:div.item "\n      Important\n    "]
    ;;   [:div.item "\n      Announcement\n    "]
    ;;   [:div.item "\n      Discussion\n    "]]]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]
    ;; [:div.ui.inverted.segment
    ;;  [:div.ui.inverted.secondary.menu
    ;;   [:div.item
    ;;    [:img.ui.small.image {:src "http://127.0.0.1:5000/static/LIGASPACE.svg"}]]
    ;;   [:div.menu
    ;;    [:a.item  [:i.user.friends.icon] ]
    ;;    [:a.active.item [:i.sitemap.icon] ]
    ;;         ;; [:a.item {:on-click #(re-frame/dispatch [:ligaspace.security.events/logout-user])}]
    ;;    [:div.ui.dropdown.item
    ;;     "\n    More\n    "
    ;;     [:i.dropdown.icon]
    ;;     [:div.menu
    ;;      [:div.item "Applications"]
    ;;      [:div.item "International Students"]
    ;;      [:div.item "Scholarships"]]]]
    ;;         ;;  [:img.ui.mini.rounded.image {:src "http://localhost:5000/static/profile.webp"}]
    ;;   ]]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]
    [:h1 "foo"]]])

(defmethod routes/panels :leagues-panel [] [leagues-panel])

(defn main-panel []
  (let [active-panel (re-frame/subscribe [::subs/active-panel])]
    (routes/panels @active-panel)))
