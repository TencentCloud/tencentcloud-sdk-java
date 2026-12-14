/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.emr.v20190103.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ExternalKdcInfo extends AbstractModel {

    /**
    * <p>realm域名</p>
    */
    @SerializedName("RealmName")
    @Expose
    private String RealmName;

    /**
    * <p>kdc地址</p>
    */
    @SerializedName("KdcHosts")
    @Expose
    private String [] KdcHosts;

    /**
    * <p>凭据模式</p>
    */
    @SerializedName("CredentialMode")
    @Expose
    private String CredentialMode;

    /**
    * <p>KAdmin地址</p>
    */
    @SerializedName("KAdminHosts")
    @Expose
    private String [] KAdminHosts;

    /**
    * <p>KAdmin的principal</p>
    */
    @SerializedName("KAdminPrincipal")
    @Expose
    private String KAdminPrincipal;

    /**
    * <p>KAdmin密码</p>
    */
    @SerializedName("KAdminPassword")
    @Expose
    private String KAdminPassword;

    /**
    * <p>凭据</p>
    */
    @SerializedName("ServiceCredentials")
    @Expose
    private ServiceCredential [] ServiceCredentials;

    /**
    * <p>依赖HDFS服务</p>
    */
    @SerializedName("DependServicesHDFS")
    @Expose
    private ExternalHdfsInfo DependServicesHDFS;

    /**
    * <p>依赖zookeeper服务</p>
    */
    @SerializedName("DependServicesZooKeeper")
    @Expose
    private ExternalZkInfo DependServicesZooKeeper;

    /**
     * Get <p>realm域名</p> 
     * @return RealmName <p>realm域名</p>
     */
    public String getRealmName() {
        return this.RealmName;
    }

    /**
     * Set <p>realm域名</p>
     * @param RealmName <p>realm域名</p>
     */
    public void setRealmName(String RealmName) {
        this.RealmName = RealmName;
    }

    /**
     * Get <p>kdc地址</p> 
     * @return KdcHosts <p>kdc地址</p>
     */
    public String [] getKdcHosts() {
        return this.KdcHosts;
    }

    /**
     * Set <p>kdc地址</p>
     * @param KdcHosts <p>kdc地址</p>
     */
    public void setKdcHosts(String [] KdcHosts) {
        this.KdcHosts = KdcHosts;
    }

    /**
     * Get <p>凭据模式</p> 
     * @return CredentialMode <p>凭据模式</p>
     */
    public String getCredentialMode() {
        return this.CredentialMode;
    }

    /**
     * Set <p>凭据模式</p>
     * @param CredentialMode <p>凭据模式</p>
     */
    public void setCredentialMode(String CredentialMode) {
        this.CredentialMode = CredentialMode;
    }

    /**
     * Get <p>KAdmin地址</p> 
     * @return KAdminHosts <p>KAdmin地址</p>
     */
    public String [] getKAdminHosts() {
        return this.KAdminHosts;
    }

    /**
     * Set <p>KAdmin地址</p>
     * @param KAdminHosts <p>KAdmin地址</p>
     */
    public void setKAdminHosts(String [] KAdminHosts) {
        this.KAdminHosts = KAdminHosts;
    }

    /**
     * Get <p>KAdmin的principal</p> 
     * @return KAdminPrincipal <p>KAdmin的principal</p>
     */
    public String getKAdminPrincipal() {
        return this.KAdminPrincipal;
    }

    /**
     * Set <p>KAdmin的principal</p>
     * @param KAdminPrincipal <p>KAdmin的principal</p>
     */
    public void setKAdminPrincipal(String KAdminPrincipal) {
        this.KAdminPrincipal = KAdminPrincipal;
    }

    /**
     * Get <p>KAdmin密码</p> 
     * @return KAdminPassword <p>KAdmin密码</p>
     */
    public String getKAdminPassword() {
        return this.KAdminPassword;
    }

    /**
     * Set <p>KAdmin密码</p>
     * @param KAdminPassword <p>KAdmin密码</p>
     */
    public void setKAdminPassword(String KAdminPassword) {
        this.KAdminPassword = KAdminPassword;
    }

    /**
     * Get <p>凭据</p> 
     * @return ServiceCredentials <p>凭据</p>
     */
    public ServiceCredential [] getServiceCredentials() {
        return this.ServiceCredentials;
    }

    /**
     * Set <p>凭据</p>
     * @param ServiceCredentials <p>凭据</p>
     */
    public void setServiceCredentials(ServiceCredential [] ServiceCredentials) {
        this.ServiceCredentials = ServiceCredentials;
    }

    /**
     * Get <p>依赖HDFS服务</p> 
     * @return DependServicesHDFS <p>依赖HDFS服务</p>
     */
    public ExternalHdfsInfo getDependServicesHDFS() {
        return this.DependServicesHDFS;
    }

    /**
     * Set <p>依赖HDFS服务</p>
     * @param DependServicesHDFS <p>依赖HDFS服务</p>
     */
    public void setDependServicesHDFS(ExternalHdfsInfo DependServicesHDFS) {
        this.DependServicesHDFS = DependServicesHDFS;
    }

    /**
     * Get <p>依赖zookeeper服务</p> 
     * @return DependServicesZooKeeper <p>依赖zookeeper服务</p>
     */
    public ExternalZkInfo getDependServicesZooKeeper() {
        return this.DependServicesZooKeeper;
    }

    /**
     * Set <p>依赖zookeeper服务</p>
     * @param DependServicesZooKeeper <p>依赖zookeeper服务</p>
     */
    public void setDependServicesZooKeeper(ExternalZkInfo DependServicesZooKeeper) {
        this.DependServicesZooKeeper = DependServicesZooKeeper;
    }

    public ExternalKdcInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExternalKdcInfo(ExternalKdcInfo source) {
        if (source.RealmName != null) {
            this.RealmName = new String(source.RealmName);
        }
        if (source.KdcHosts != null) {
            this.KdcHosts = new String[source.KdcHosts.length];
            for (int i = 0; i < source.KdcHosts.length; i++) {
                this.KdcHosts[i] = new String(source.KdcHosts[i]);
            }
        }
        if (source.CredentialMode != null) {
            this.CredentialMode = new String(source.CredentialMode);
        }
        if (source.KAdminHosts != null) {
            this.KAdminHosts = new String[source.KAdminHosts.length];
            for (int i = 0; i < source.KAdminHosts.length; i++) {
                this.KAdminHosts[i] = new String(source.KAdminHosts[i]);
            }
        }
        if (source.KAdminPrincipal != null) {
            this.KAdminPrincipal = new String(source.KAdminPrincipal);
        }
        if (source.KAdminPassword != null) {
            this.KAdminPassword = new String(source.KAdminPassword);
        }
        if (source.ServiceCredentials != null) {
            this.ServiceCredentials = new ServiceCredential[source.ServiceCredentials.length];
            for (int i = 0; i < source.ServiceCredentials.length; i++) {
                this.ServiceCredentials[i] = new ServiceCredential(source.ServiceCredentials[i]);
            }
        }
        if (source.DependServicesHDFS != null) {
            this.DependServicesHDFS = new ExternalHdfsInfo(source.DependServicesHDFS);
        }
        if (source.DependServicesZooKeeper != null) {
            this.DependServicesZooKeeper = new ExternalZkInfo(source.DependServicesZooKeeper);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "RealmName", this.RealmName);
        this.setParamArraySimple(map, prefix + "KdcHosts.", this.KdcHosts);
        this.setParamSimple(map, prefix + "CredentialMode", this.CredentialMode);
        this.setParamArraySimple(map, prefix + "KAdminHosts.", this.KAdminHosts);
        this.setParamSimple(map, prefix + "KAdminPrincipal", this.KAdminPrincipal);
        this.setParamSimple(map, prefix + "KAdminPassword", this.KAdminPassword);
        this.setParamArrayObj(map, prefix + "ServiceCredentials.", this.ServiceCredentials);
        this.setParamObj(map, prefix + "DependServicesHDFS.", this.DependServicesHDFS);
        this.setParamObj(map, prefix + "DependServicesZooKeeper.", this.DependServicesZooKeeper);

    }
}

