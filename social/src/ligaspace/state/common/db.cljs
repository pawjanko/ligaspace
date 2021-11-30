(ns ligaspace.state.common.db)

(def default-db
  {:user-info nil
   #_:loading #_{:teams-panel true}
   #_:failure #_{:teams-panel false}
   :active {:team-invite false}
   :entities {:teams []}})

