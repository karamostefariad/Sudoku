# If the first argument is "play" or "create"...
ifeq (play,$(firstword $(MAKECMDGOALS)))
  # use the rest as arguments for "play"
  PLAY_ARGS := $(wordlist 2,$(words $(MAKECMDGOALS)),$(MAKECMDGOALS))
  # ...and turn them into do-nothing targets
  $(eval $(PLAY_ARGS):;@:)
endif

ifeq (create,$(firstword $(MAKECMDGOALS)))
  # use the rest as arguments for "create"
  CREATE_ARGS := $(wordlist 2,$(words $(MAKECMDGOALS)),$(MAKECMDGOALS))
  # ...and turn them into do-nothing targets
  $(eval $(CREATE_ARGS):;@:)
endif

### VARIABLES ###

JC = javac
JCFLAGS = -encoding UTF-8 -implicit:none
JVM = java

SRCDIR = ./src
OUTDIR = ./out
DOCDIR = ./doc
OFILES = $(subst src/,out/,$(subst .java,.class,$(shell find $(SRCDIR)/ -name *.java)))

### REGLES ESSENTIELLES ###

$(OUTDIR)/%.class : $(SRCDIR)/%.java
	@mkdir -p $(@D)
	${JC} ${JCFLAGS} -cp $(SRCDIR) -d $(@D) $<

$(OUTDIR)/Main.class : $(OFILES)

$(OUTDIR)/MainCreateGrid.class : $(SRCDIR)/MainCreateGrid.java
	@mkdir -p $(@D)
	${JC} ${JCFLAGS} -cp $(SRCDIR) -d $(@D) $<

$(OUTDIR)/MainPlayGrid.class : $(SRCDIR)/MainPlayGrid.java
	@mkdir -p $(@D)
	${JC} ${JCFLAGS} -cp $(SRCDIR) -d $(@D) $<

### REGLES OPTIONNELLES ###

create : $(OUTDIR)/MainCreateGrid.class
	${JVM} -cp $(OUTDIR) MainCreateGrid $(CREATE_ARGS)

play : $(OUTDIR)/MainPlayGrid.class
	${JVM} -cp $(OUTDIR) MainPlayGrid $(PLAY_ARGS)

clean :
	-rm -rf $(OUTDIR)
	-rm -rf $(DOCDIR)

mrproper : clean $(OUTDIR)/Main.class

doc :
	javadoc -d $(DOCDIR) $(SRCDIR)/*.java
 
seedoc :
	firefox doc/index.html &

### BUTS FACTICES ###

.PHONY : play create clean mrproper

### FIN ###
