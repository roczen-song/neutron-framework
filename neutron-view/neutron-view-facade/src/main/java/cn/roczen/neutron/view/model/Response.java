package cn.roczen.neutron.view.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Response {
    protected Map<String, Serializable> info;
    protected Object payload;
    protected String uuid;

    public Response(String uuid, Object payload) {
        this.payload = payload;
        this.uuid = uuid;
    }

    public Response(String uuid, Object payload, Map<String, Serializable> info) {
        this.uuid = uuid;
        this.payload = payload;
        this.info = info;
    }


    public static ResponseBuilder builder() {
        return new ResponseBuilder();
    }


    public Map<String, Serializable> addInfo(String key, Serializable value) {
        this.info.put(key, value);
        return this.info;
    }


    public static class ResponseBuilder {
        private Map<String, Serializable> info;
        private Object payload;
        private String uuid;

        ResponseBuilder() {
        }

        public ResponseBuilder info(final Map<String, Serializable> info) {
            this.info = info;
            return this;
        }

        public ResponseBuilder info(String key, Serializable value) {
            if (this.info == null) this.info = new HashMap<>();
            this.info.put(key, value);
            return this;
        }

        public ResponseBuilder payload(final Object payload) {
            this.payload = payload;
            return this;
        }

        public ResponseBuilder uuid(final String uuid) {
            this.uuid = uuid;
            return this;
        }

        public Response build() {
            if (info == null) info = new HashMap<>();
            return new Response(this.uuid, this.payload, info);
        }

    }
}
