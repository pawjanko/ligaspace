(defproject ligaspace.brain "0.1.0-SNAPSHOT"
  :description "FIXME: write description"
  :url "http://example.com/FIXME"
  :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
            :url  "https://www.eclipse.org/legal/epl-2.0/"}
  :dependencies [[org.clojure/clojure "1.10.1"]
                 [ring "1.9.4"]
                 [ring/ring-defaults "0.3.3"]
                 [metosin/reitit "0.5.15"]
                 [metosin/muuntaja "0.6.8"]
                 [org.postgresql/postgresql "42.2.23"]
                 [org.clojure/java.jdbc "0.7.12"]
                 [com.layerware/hugsql "0.5.1"]
                 [com.taoensso/timbre "5.1.2"]
                 [com.fzakaria/slf4j-timbre "0.3.21"]
                 [migratus "1.3.5"]
                 [com.novemberain/langohr "5.2.0"]
                 [mount "0.1.16"]
                 [cheshire "5.10.0"]
                 [tick "0.4.32"]
                 [amazonica "0.3.156" :exclusions [com.amazonaws/aws-java-sdk
                                                   com.amazonaws/amazon-kinesis-client
                                                   com.amazonaws/dynamodb-streams-kinesis-adapter]]
                 [com.amazonaws/aws-java-sdk-core "1.11.968"]
                 [com.amazonaws/aws-java-sdk-s3 "1.11.968"]
                 [hikari-cp "2.13.0"]
                 [pg-types "3.0.0"]
                 [ring-cors "0.1.13"]
                 [ovotech/ring-jwt "2.2.1"]
                 [borkdude/sci "0.2.7"]
                 [camel-snake-kebab "0.4.2"]]
  :plugins [[migratus-lein "0.7.3"]]
  :profiles {:uberjar {:aot :all}}
  :repl-options {:init-ns ligaspace.brain.core}
  :main ligaspace.brain.core
  :migratus {:store         :database ; TODO change this config
             :migration-dir "migrations"
             :db            {:classname   "org.postgresql.Driver"
                             :subprotocol "postgres"
                             :subname     "//localhost/ligaspace"
                             :user        "postgres"
                             :password    "postgres"}})
