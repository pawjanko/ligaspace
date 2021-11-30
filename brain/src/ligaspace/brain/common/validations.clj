(ns ligaspace.brain.common.validations)


(def team-handle
  [:team-handle  [:and
                  [:string {:error/message "Uchwyt drużyny powinien mieć od 4 do 20 znaków długości"
                            :min           4
                            :max           20}]
                  [:re {:error/message "Uchwyt drużyny może się składać jedynie ze znaków alfanumerycznych i _"} #"^[a-zA-Z0-9-]+$"]]])
