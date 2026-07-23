CC = javac
PROJDIR=warshell
WAR=demo.war
IN=ShellServlet.java
RSC=servlet-api.jar
OUT=build/classes
WEBAPPS=/usr/local/tomcat/webapps

war: build
	jar -cvf $(WAR) -C $(PROJDIR) .
	docker cp $(WAR) geoserver:$(WEBAPPS)

build:
	$(CC) --release 17 -cp $(RSC) -d build/classes $(IN)
	cp -r $(OUT) $(PROJDIR)/WEB-INF/
	cp shell.xml $(PROJDIR)/WEB-INF/web.xml

stage:
	docker cp $(WAR) geoserver:/usr/local/tomcat/webapps

message:
	javac -d build/ com/example/lab/SafeMessage.java CreateMessage.java
	java -cp build/ CreateMessage

debugwar: debug
	jar -cvf $(WAR) -C $(PROJDIR) .
	docker cp $(WAR) geoserver:$(WEBAPPS)

debug:
	$(CC) --release 17 -d build/classes com/example/lab/SafeMessage.java -cp $(RSC) DebugServlet.java
	cp -r $(OUT) $(PROJDIR)/WEB-INF
	cp debug.xml $(PROJDIR)/WEB-INF/web.xml

start:
	docker run --rm -d -p 8600:8080 --name geoserver -e GEOSERVER_ADMIN_PASSWORD=myawesomegeoserver -e GEOSERVER_ADMIN_USER=admin kartoza/geoserver:2.28.3


clean:
	docker exec geoserver rm /usr/local/tomcat/webapps/$(WAR) || true
	rm -rf $(PROJDIR)/WEB-INF/classes
	rm -rf build/
	rm -f $(WAR)
