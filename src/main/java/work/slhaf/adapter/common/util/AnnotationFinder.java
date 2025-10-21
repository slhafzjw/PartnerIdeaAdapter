package work.slhaf.adapter.common.util;

import com.intellij.openapi.project.Project;
import com.intellij.psi.JavaPsiFacade;
import com.intellij.psi.PsiClass;
import com.intellij.psi.search.GlobalSearchScope;
import com.intellij.psi.search.searches.AnnotatedElementsSearch;
import org.jetbrains.annotations.NotNull;
import work.slhaf.adapter.common.Constant;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * 查找被 annotationFqn 标注且注解 value（或单个 value 元素）等于 wantedValue 的类
 */
public class AnnotationFinder {

    @NotNull
    public static Collection<PsiClass> findAnnotatedClassesWithValue(@NotNull Project project,
                                                                     @NotNull String annotationFqn,
                                                                     String wantedValue) {
        GlobalSearchScope scope = GlobalSearchScope.projectScope(project);

        PsiClass annotationClass = JavaPsiFacade.getInstance(project).findClass(annotationFqn, scope);
        if (annotationClass == null) return List.of();

        Collection<PsiClass> found = new ArrayList<>();

        Collection<PsiClass> classes = AnnotatedElementsSearch.searchPsiClasses(annotationClass, scope).findAll();
        PsiClass[] array = classes.toArray(new PsiClass[]{});
        if (wantedValue != null && !wantedValue.isEmpty()) {
            for (PsiClass psiClass : array) {
                if (psiClass.getAnnotation(annotationFqn).findAttributeValue(Constant.Capability.CAPABILITY_VALUE).getText().equals(wantedValue)) {
                    found.add(psiClass);
                }
            }
        } else {
            for (PsiClass psiClass : array) {
                if (psiClass.getAnnotation(annotationFqn) != null) {
                    found.add(psiClass);
                }
            }
        }

        return found;
    }

}
