package com.nuralla.repolombok.processor;

import com.nuralla.repolombok.annotation.AutoRepoMethods;

import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.ProcessingEnvironment;
import javax.annotation.processing.RoundEnvironment;
import javax.annotation.processing.SupportedAnnotationTypes;
import javax.annotation.processing.SupportedSourceVersion;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import javax.tools.Diagnostic;            // <- IMPORTANT import
import java.util.Set;

@SupportedAnnotationTypes("com.nuralla.repolombok.annotation.AutoRepoMethods")
@SupportedSourceVersion(SourceVersion.RELEASE_21)
public class RepoMethodProcessor extends AbstractProcessor {

	@Override
    public synchronized void init(ProcessingEnvironment processingEnv) {
        super.init(processingEnv);
        processingEnv.getMessager().printMessage(
                Diagnostic.Kind.NOTE, "✅ AutoRepoProcessor initialized!"
        );
    }
	
    @Override
    public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
        for (Element element : roundEnv.getElementsAnnotatedWith(AutoRepoMethods.class)) {
            processingEnv.getMessager().printMessage(
                Diagnostic.Kind.NOTE,
                "RepoLombok detected: " + element.toString()
            );
        }
        return true;
    }
}
