import React from 'react';
import { Routes, Route, Navigate } from 'react-router-dom';

// Layout
import MainLayout from '../layouts/MainLayout';
import AdminLayout from '../layouts/AdminLayout';

// Pages
import LoginPage from '../features/auth/pages/LoginPage';
import SignUpPage from "../features/auth/pages/SignUpPage";
import VerifyPage from "../features/auth/pages/VerifyPage";
import ProductListPage from "../features/product-list/pages/ProductListPage";
import ProductDetailsPage from "../features/product-details/pages/ProductDetailsPage";
import ShoppingCart from "../features/shopping-cart/pages/ShoppingCart";
import ProfileContent from "../features/user-profile/components/profile-content/ProfileContent";
import OrderHistoryContent from "../features/user-profile/components/orders-content/OrderHistoryContent";
import ProductManagementPage from "../features/admin-product-management/pages/ProductManagementPage";
import OrderManagementPage from "../features/admin-order-management/pages/OrderManagementPage";

import RequireUserAuth from "../components/RequireUserAuth";
import RequireAdminAuth from "../components/RequireAdminAuth";
import SupplierManagementPage from "../features/admin-supplier-management/pages/SupplierManagementPage";
import AccountManagementPage from "../features/admin-account-management/pages/AccountManagementPage";
import CategoryManagementPage from "../features/admin-category-management/pages/CategoryManagementPage";
import NotifyPage from "../components/notify-page/NotifyPage";
import {ForgotPasswordPage} from "../features/auth/pages/ForgotPasswordPage";
import {ResetPasswordPage} from "../features/auth/pages/ResetPasswordPage";
import Dashboard from "../features/admin-dashboard/pages/DashboardOverview";
import AccountPage from "../features/user-profile/pages/AccountPage";

const AppRoutes = () => {
    return (
        <Routes>
            {/* Routes công khai */}
            <Route path="/login" element={<LoginPage />} />
            <Route path="/register" element={<SignUpPage />} />
            <Route path="/verify" element={<VerifyPage />} />
            <Route path="/notify" element={<NotifyPage />} />
            <Route path="/forgot-password" element={<ForgotPasswordPage />} />
            <Route path="/reset-password" element={<ResetPasswordPage />} />

            {/* Admin routes */}
            <Route element={<RequireAdminAuth />}>
                <Route element={<AdminLayout />}>
                    <Route path="/admin/dashboard" element={<Dashboard />} />
                    <Route path="/admin/product-management" element={<ProductManagementPage />} />
                    <Route path="/admin/order-management" element={<OrderManagementPage />} />
                    <Route path="/admin/supplier-management" element={<SupplierManagementPage />} />
                    <Route path="/admin/category-management" element={<CategoryManagementPage />} />
                    <Route path="/admin/account-management" element={<AccountManagementPage />} />
                </Route>
            </Route>

            {/* User routes có header */}
            <Route element={<MainLayout />}>
                <Route path="/" element={<Navigate replace to="/product-list" />} />
                <Route path="/product-list" element={<ProductListPage />} />
                <Route path="/product-detail/:slug" element={<ProductDetailsPage />} />

                <Route element={<RequireUserAuth />}>
                    <Route path="/shopping-cart" element={<ShoppingCart />} />
                    <Route path="/profile" element={<AccountPage />}>
                        <Route index element={<ProfileContent />}/>
                        <Route path="orders" element={<OrderHistoryContent />}/>

                    </Route>
                </Route>
            </Route>

            {/*Nếu path không tồn tại*/}
            <Route path="*" element={<Navigate replace to="/product-list" />} />
        </Routes>
    );
};

export default AppRoutes;