package work.slhaf.adapter.common.util;

import com.intellij.psi.PsiMethod;
import com.intellij.psi.PsiParameter;

public final class ElementUtil {

    public static class Method{

        public static String getMethodSignature(PsiMethod method) {
            StringBuilder sb = new StringBuilder();
            sb.append(method.getReturnType().getPresentableText()).append(" ");
            sb.append(method.getName()).append("(");
            for (PsiParameter parameter : method.getParameterList().getParameters()) {
                sb.append(parameter.getType().getPresentableText()).append(" ");
            }
            sb.append(")");
            return sb.toString();
        }

        public static String getMethodToolTipText(PsiMethod targetMethod) {
            if (targetMethod == null) {
                return "未找到可跳转的方法";
            }
            StringBuilder toolTipText = new StringBuilder();
            String methodName = targetMethod.getName();
            String className = targetMethod.getContainingClass().getName();
            toolTipText.append("点击跳转至 ").append(className).append(" 内的 ").append(methodName).append(" 方法");
            return toolTipText.toString();
        }

    }

}
