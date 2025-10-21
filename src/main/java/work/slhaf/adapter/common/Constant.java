package work.slhaf.adapter.common;

import com.intellij.openapi.util.IconLoader;

import javax.swing.*;


public class Constant {

    public static class Capability {
        public static final String CAPABILITY_METHOD_ANNOTATION = "work.slhaf.partner.api.agent.factory.capability.annotation.CapabilityMethod";
        public static final String CAPABILITY_CORE_ANNOTATION = "work.slhaf.partner.api.agent.factory.capability.annotation.CapabilityCore";
        public static final String CAPABILITY_ANNOTATION = "work.slhaf.partner.api.agent.factory.capability.annotation.Capability";
        public static final String CAPABILITY_VALUE = "value";

        public static final String COORDINATE_MANAGER_ANNOTATION = "work.slhaf.partner.api.agent.factory.capability.annotation.CoordinateManager";
        public static final String TO_COORDINATE_ANNOTATION = "work.slhaf.partner.api.agent.factory.capability.annotation.ToCoordinated";
        public static final String COORDINATED_ANNOTATION = "work.slhaf.partner.api.agent.factory.capability.annotation.Coordinated";
        public static final String COORDINATED_VALUE = "capability";
    }

    public static class Common {
        public static Icon CAPABILITY_TO_IMPLEMENT;
        public static Icon IMPLEMENT_TO_CAPABILITY;
        public static Icon LACK_CAPABILITY_METHOD;
        public static Icon LACK_IMPLEMENT_METHOD;

        static {
            CAPABILITY_TO_IMPLEMENT = IconLoader.getIcon("icons/capability_to_implement.svg", Constant.class);
            IMPLEMENT_TO_CAPABILITY = IconLoader.getIcon("icons/implement_to_capability.svg", Constant.class);
            LACK_CAPABILITY_METHOD = IconLoader.getIcon("icons/lack_capability_method.svg", Constant.class);
            LACK_IMPLEMENT_METHOD = IconLoader.getIcon("icons/lack_implement_method.svg", Constant.class);
        }
    }
}
